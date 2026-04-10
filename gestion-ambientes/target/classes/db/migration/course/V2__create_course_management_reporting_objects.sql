create index if not exists idx_group_catalog on groups (faculty_name, school_name, cycle_name);
create index if not exists idx_group_course on groups (id_course);
create index if not exists idx_group_catalog_ci on groups ((lower(faculty_name)), (lower(school_name)), (lower(cycle_name)));
create index if not exists idx_academic_catalog_active_lookup on academic_catalog ((lower(faculty_name)), (lower(school_name)), (lower(cycle_name))) where is_active = true;
create index if not exists idx_course_assignments_teacher on course_assignments (id_teacher);
create index if not exists idx_course_assignments_group on course_assignments (id_group);

create or replace view vw_course_assignment_detail as
select
    ca.id_course_assignment,
    t.id_teacher as teacher_id,
    t.full_name as teacher_full_name,
    t.email as teacher_email,
    g.id_group as group_id,
    g.group_number,
    g.capacity,
    g.faculty_name,
    g.school_name,
    g.cycle_name,
    g.course_type,
    c.id_course as course_id,
    c.code as course_code,
    c.name as course_name,
    c.total_hours
from course_assignments ca
join teacher t on t.id_teacher = ca.id_teacher
join groups g on g.id_group = ca.id_group
join courses c on c.id_course = g.id_course;

create materialized view if not exists mv_course_assignment_detail as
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
        v.id_course_assignment,
        v.teacher_id,
        v.teacher_full_name,
        v.teacher_email,
        v.group_id,
        v.group_number,
        v.capacity,
        v.faculty_name,
        v.school_name,
        v.cycle_name,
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
        g.faculty_name,
        g.school_name,
        g.cycle_name,
        g.course_type,
        c.id_course,
        c.code,
        c.name,
        c.total_hours
    from groups g
    join courses c on c.id_course = g.id_course
    where lower(g.faculty_name) = lower(p_faculty_name)
      and lower(g.school_name) = lower(p_school_name)
      and lower(g.cycle_name) = lower(p_cycle_name);
$$;

create or replace procedure sp_refresh_course_assignment_detail_cache()
language plpgsql
as $$
begin
    refresh materialized view mv_course_assignment_detail;
end;
$$;

call sp_refresh_course_assignment_detail_cache();
