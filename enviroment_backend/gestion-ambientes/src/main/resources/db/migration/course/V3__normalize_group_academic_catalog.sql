alter table groups
    add column if not exists academic_catalog_id bigint;

drop procedure if exists sp_refresh_course_assignment_detail_cache();
drop function if exists fn_course_assignment_detail();
drop function if exists fn_groups_by_catalog(varchar, varchar, varchar);
drop materialized view if exists mv_course_assignment_detail;
drop view if exists vw_course_assignment_detail;

update groups g
set academic_catalog_id = ac.id
from academic_catalog ac
where g.academic_catalog_id is null
  and lower(trim(g.faculty_name)) = lower(trim(ac.faculty_name))
  and lower(trim(g.school_name)) = lower(trim(ac.school_name))
  and lower(trim(g.cycle_name)) = lower(trim(ac.cycle_name));

do $$
begin
    if exists (select 1 from groups where academic_catalog_id is null) then
        raise exception 'No se pudo normalizar groups.academic_catalog_id porque existen grupos sin catálogo académico equivalente';
    end if;
end $$;

alter table groups
    alter column academic_catalog_id set not null;

do $$
begin
    if not exists (
        select 1
        from pg_constraint
        where conname = 'fk_groups_academic_catalog'
    ) then
        alter table groups
            add constraint fk_groups_academic_catalog
                foreign key (academic_catalog_id) references academic_catalog (id);
    end if;
end $$;

create index if not exists idx_group_academic_catalog on groups (academic_catalog_id);

drop index if exists idx_group_catalog;
drop index if exists idx_group_catalog_ci;

alter table groups
    drop column if exists faculty_name,
    drop column if exists school_name,
    drop column if exists cycle_name;

create or replace view vw_course_assignment_detail as
select
    ca.id_course_assignment,
    t.id_teacher as teacher_id,
    t.full_name as teacher_full_name,
    t.email as teacher_email,
    g.id_group as group_id,
    g.group_number,
    g.capacity,
    ac.id as academic_catalog_id,
    ac.faculty_name,
    ac.school_name,
    ac.cycle_name,
    ac.is_active as academic_catalog_active,
    g.course_type,
    c.id_course as course_id,
    c.code as course_code,
    c.name as course_name,
    c.total_hours
from course_assignments ca
join teacher t on t.id_teacher = ca.id_teacher
join groups g on g.id_group = ca.id_group
join academic_catalog ac on ac.id = g.academic_catalog_id
join courses c on c.id_course = g.id_course;

create materialized view mv_course_assignment_detail as
select *
from vw_course_assignment_detail
with no data;

create unique index if not exists idx_mv_course_assignment_detail_id on mv_course_assignment_detail (id_course_assignment);
create index if not exists idx_mv_course_assignment_detail_teacher on mv_course_assignment_detail (teacher_id);
create index if not exists idx_mv_course_assignment_detail_group on mv_course_assignment_detail (group_id);

create or replace function fn_course_assignment_detail()
returns table (
    id_course_assignment bigint,
    teacher_id bigint,
    teacher_full_name varchar,
    teacher_email varchar,
    group_id bigint,
    group_number varchar,
    capacity integer,
    academic_catalog_id bigint,
    faculty_name varchar,
    school_name varchar,
    cycle_name varchar,
    academic_catalog_active boolean,
    course_type varchar,
    course_id bigint,
    course_code varchar,
    course_name varchar,
    total_hours integer
)
language sql
stable
as $$
    select
        v.id_course_assignment,
        v.teacher_id,
        v.teacher_full_name,
        v.teacher_email,
        v.group_id,
        v.group_number,
        v.capacity,
        v.academic_catalog_id,
        v.faculty_name,
        v.school_name,
        v.cycle_name,
        v.academic_catalog_active,
        v.course_type,
        v.course_id,
        v.course_code,
        v.course_name,
        v.total_hours
    from vw_course_assignment_detail v;
$$;

create or replace function fn_groups_by_catalog(
    p_faculty_name varchar,
    p_school_name varchar,
    p_cycle_name varchar
)
returns table (
    id_group bigint,
    group_number varchar,
    capacity integer,
    academic_catalog_id bigint,
    faculty_name varchar,
    school_name varchar,
    cycle_name varchar,
    course_type varchar,
    course_id bigint,
    course_code varchar,
    course_name varchar,
    total_hours integer
)
language sql
stable
as $$
    select
        g.id_group,
        g.group_number,
        g.capacity,
        ac.id,
        ac.faculty_name,
        ac.school_name,
        ac.cycle_name,
        g.course_type,
        c.id_course,
        c.code,
        c.name,
        c.total_hours
    from groups g
    join academic_catalog ac on ac.id = g.academic_catalog_id
    join courses c on c.id_course = g.id_course
    where lower(ac.faculty_name) = lower(p_faculty_name)
      and lower(ac.school_name) = lower(p_school_name)
      and lower(ac.cycle_name) = lower(p_cycle_name);
$$;

create or replace procedure sp_refresh_course_assignment_detail_cache()
language plpgsql
as $$
begin
    refresh materialized view mv_course_assignment_detail;
end;
$$;

call sp_refresh_course_assignment_detail_cache();
