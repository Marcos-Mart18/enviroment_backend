-- public.academic_catalog definition

-- Drop table

-- DROP TABLE public.academic_catalog;

CREATE TABLE public.academic_catalog (
	id_academic_catalog bigserial NOT NULL,
	code varchar(20) NOT NULL,
	"name" varchar(150) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT academic_catalog_pkey PRIMARY KEY (id_academic_catalog)
);


-- public.building definition

-- Drop table

-- DROP TABLE public.building;

CREATE TABLE public.building (
	id_building bigserial NOT NULL,
	"name" varchar(100) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT building_pkey PRIMARY KEY (id_building)
);


-- public.category_resource definition

-- Drop table

-- DROP TABLE public.category_resource;

CREATE TABLE public.category_resource (
	id_category_resource bigserial NOT NULL,
	"name" varchar(100) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT category_resource_pkey PRIMARY KEY (id_category_resource)
);


-- public.course_type definition

-- Drop table

-- DROP TABLE public.course_type;

CREATE TABLE public.course_type (
	id_course_type serial4 NOT NULL,
	"name" varchar(50) NOT NULL,
	CONSTRAINT course_type_pkey PRIMARY KEY (id_course_type)
);


-- public.faculty definition

-- Drop table

-- DROP TABLE public.faculty;

CREATE TABLE public.faculty (
	id_faculty serial4 NOT NULL,
	"name" varchar(150) NOT NULL,
	CONSTRAINT faculty_name_key UNIQUE (name),
	CONSTRAINT faculty_pkey PRIMARY KEY (id_faculty)
);


-- public.generation_log definition

-- Drop table

-- DROP TABLE public.generation_log;

CREATE TABLE public.generation_log (
	id_log bigserial NOT NULL,
	generation_date timestamp DEFAULT CURRENT_TIMESTAMP NOT NULL,
	total_assignments int4 NULL,
	successful_assignments int4 NULL,
	failed_assignments int4 NULL,
	execution_time_seconds int4 NULL,
	status varchar(20) NOT NULL,
	observations text NULL,
	CONSTRAINT generation_log_pkey PRIMARY KEY (id_log)
);


-- public."plan" definition

-- Drop table

-- DROP TABLE public."plan";

CREATE TABLE public."plan" (
	id_plan serial4 NOT NULL,
	"name" varchar(100) NOT NULL,
	CONSTRAINT plan_pkey PRIMARY KEY (id_plan)
);


-- public."role" definition

-- Drop table

-- DROP TABLE public."role";

CREATE TABLE public."role" (
	id_role bigserial NOT NULL,
	"name" varchar(50) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT role_name_key UNIQUE (name),
	CONSTRAINT role_pkey PRIMARY KEY (id_role)
);


-- public.severity definition

-- Drop table

-- DROP TABLE public.severity;

CREATE TABLE public.severity (
	id_severity bigserial NOT NULL,
	"name" varchar(50) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT severity_pkey PRIMARY KEY (id_severity)
);


-- public.state definition

-- Drop table

-- DROP TABLE public.state;

CREATE TABLE public.state (
	id_state bigserial NOT NULL,
	"name" varchar(50) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT state_pkey PRIMARY KEY (id_state)
);


-- public.status definition

-- Drop table

-- DROP TABLE public.status;

CREATE TABLE public.status (
	id_status bigserial NOT NULL,
	"name" varchar(50) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT status_pkey PRIMARY KEY (id_status)
);


-- public.teacher definition

-- Drop table

-- DROP TABLE public.teacher;

CREATE TABLE public.teacher (
	id_teacher bigserial NOT NULL,
	"name" varchar(100) NOT NULL,
	last_name varchar(100) NOT NULL,
	email varchar(150) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT teacher_email_key UNIQUE (email),
	CONSTRAINT teacher_pkey PRIMARY KEY (id_teacher)
);


-- public.type_academic_space definition

-- Drop table

-- DROP TABLE public.type_academic_space;

CREATE TABLE public.type_academic_space (
	id_type_academic_space bigserial NOT NULL,
	"name" varchar(100) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT type_academic_space_pkey PRIMARY KEY (id_type_academic_space)
);


-- public.type_assignment definition

-- Drop table

-- DROP TABLE public.type_assignment;

CREATE TABLE public.type_assignment (
	id_type_assignment bigserial NOT NULL,
	"name" varchar(100) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT type_assignment_pkey PRIMARY KEY (id_type_assignment)
);


-- public.type_hour definition

-- Drop table

-- DROP TABLE public.type_hour;

CREATE TABLE public.type_hour (
	id_type_hour bigserial NOT NULL,
	type_hour varchar(50) NOT NULL,
	CONSTRAINT type_hour_pkey PRIMARY KEY (id_type_hour)
);


-- public.user_profile definition

-- Drop table

-- DROP TABLE public.user_profile;

CREATE TABLE public.user_profile (
	id_user_profile bigserial NOT NULL,
	names varchar(100) NOT NULL,
	last_name varchar(100) NOT NULL,
	email varchar(150) NOT NULL,
	phone_number varchar(20) NULL,
	address text NULL,
	dob date NULL,
	profile_picture text NULL,
	created_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	updated_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT user_profile_email_key UNIQUE (email),
	CONSTRAINT user_profile_pkey PRIMARY KEY (id_user_profile)
);
CREATE INDEX idx_user_email_active ON public.user_profile USING btree (email) WHERE (is_active = true);


-- public.week_day definition

-- Drop table

-- DROP TABLE public.week_day;

CREATE TABLE public.week_day (
	id_week_day bigserial NOT NULL,
	"name" varchar(20) NOT NULL,
	is_active bool DEFAULT true NULL,
	CONSTRAINT week_day_pkey PRIMARY KEY (id_week_day)
);


-- public.auth_user definition

-- Drop table

-- DROP TABLE public.auth_user;

CREATE TABLE public.auth_user (
	id_auth_user bigserial NOT NULL,
	username varchar(50) NOT NULL,
	"password" varchar(255) NOT NULL,
	is_active bool DEFAULT true NULL,
	id_user_profile int8 NOT NULL,
	CONSTRAINT auth_user_id_user_profile_key UNIQUE (id_user_profile),
	CONSTRAINT auth_user_pkey PRIMARY KEY (id_auth_user),
	CONSTRAINT auth_user_username_key UNIQUE (username),
	CONSTRAINT fk_auth_profile FOREIGN KEY (id_user_profile) REFERENCES public.user_profile(id_user_profile)
);
CREATE INDEX idx_auth_user_profile ON public.auth_user USING btree (id_user_profile);


-- public.auth_user_role definition

-- Drop table

-- DROP TABLE public.auth_user_role;

CREATE TABLE public.auth_user_role (
	id_auth_user_role bigserial NOT NULL,
	id_auth_user int8 NOT NULL,
	id_role int8 NOT NULL,
	CONSTRAINT auth_user_role_pkey PRIMARY KEY (id_auth_user_role),
	CONSTRAINT fk_user_role_role FOREIGN KEY (id_role) REFERENCES public."role"(id_role),
	CONSTRAINT fk_user_role_user FOREIGN KEY (id_auth_user) REFERENCES public.auth_user(id_auth_user)
);
CREATE INDEX idx_aur_role ON public.auth_user_role USING btree (id_role);
CREATE INDEX idx_aur_user ON public.auth_user_role USING btree (id_auth_user);


-- public.courses definition

-- Drop table

-- DROP TABLE public.courses;

CREATE TABLE public.courses (
 	id_course bigserial NOT NULL,
 	code varchar(20) NOT NULL,
 	"name" varchar(150) NOT NULL,
 	total_hours int4 NULL,
 	is_active bool DEFAULT true NULL,
 	description text NULL,
 	credits int4 DEFAULT 0 NULL,
 	modality varchar(20) DEFAULT 'presencial'::character varying NULL,
 	duration int4 NULL,
 	theoretical_hours int4 DEFAULT 0 NULL,
 	practical_hours int4 DEFAULT 0 NULL,
 	is_heavy bool DEFAULT false NOT NULL,
 	id_course_type int4 NULL,
 	id_plan int4 NULL,
 	CONSTRAINT courses_code_key UNIQUE (code),
 	CONSTRAINT courses_pkey PRIMARY KEY (id_course),
 	CONSTRAINT fk_course_plan FOREIGN KEY (id_plan) REFERENCES public."plan"(id_plan),
 	CONSTRAINT fk_course_type FOREIGN KEY (id_course_type) REFERENCES public.course_type(id_course_type)
);
CREATE INDEX idx_course_code ON public.courses USING btree (code);


-- public.flat definition

-- Drop table

-- DROP TABLE public.flat;

CREATE TABLE public.flat (
	id_flat serial4 NOT NULL,
	flat_number int4 NOT NULL,
	is_active bool DEFAULT true NULL,
	id_building int4 NOT NULL,
	CONSTRAINT flat_pkey PRIMARY KEY (id_flat),
	CONSTRAINT fk_flat_building FOREIGN KEY (id_building) REFERENCES public.building(id_building)
);


-- public.floor definition

-- Drop table

-- DROP TABLE public.floor;

CREATE TABLE public.floor (
	id_floor bigserial NOT NULL,
	floor_number int4 NOT NULL,
	is_active bool DEFAULT true NULL,
	id_building int8 NOT NULL,
	CONSTRAINT floor_pkey PRIMARY KEY (id_floor),
	CONSTRAINT fk_floor_building FOREIGN KEY (id_building) REFERENCES public.building(id_building)
);
CREATE INDEX idx_floor_building ON public.floor USING btree (id_building);


-- public.professional_school definition

-- Drop table

-- DROP TABLE public.professional_school;

CREATE TABLE public.professional_school (
	id_professional_school serial4 NOT NULL,
	"name" varchar(150) NOT NULL,
	id_faculty int4 NOT NULL,
	CONSTRAINT professional_school_pkey PRIMARY KEY (id_professional_school),
	CONSTRAINT fk_school_faculty FOREIGN KEY (id_faculty) REFERENCES public.faculty(id_faculty)
);


-- public.refresh_token definition

-- Drop table

-- DROP TABLE public.refresh_token;

CREATE TABLE public.refresh_token (
	id_refresh_token bigserial NOT NULL,
	refresh_token text NOT NULL,
	created_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	expiry_date timestamp NOT NULL,
	revoked_at timestamp NULL,
	is_active bool DEFAULT true NULL,
	id_auth_user int8 NOT NULL,
	CONSTRAINT refresh_token_pkey PRIMARY KEY (id_refresh_token),
	CONSTRAINT fk_refresh_user FOREIGN KEY (id_auth_user) REFERENCES public.auth_user(id_auth_user)
);


-- public.resource_type definition

-- Drop table

-- DROP TABLE public.resource_type;

CREATE TABLE public.resource_type (
	id_resource_type bigserial NOT NULL,
	"name" varchar(100) NOT NULL,
	is_active bool DEFAULT true NULL,
	id_category_resource int8 NOT NULL,
	CONSTRAINT resource_type_pkey PRIMARY KEY (id_resource_type),
	CONSTRAINT fk_type_category FOREIGN KEY (id_category_resource) REFERENCES public.category_resource(id_category_resource)
);
CREATE INDEX idx_rt_category ON public.resource_type USING btree (id_category_resource);


-- public.teacher_availability definition

-- Drop table

-- DROP TABLE public.teacher_availability;

CREATE TABLE public.teacher_availability (
	id_availability bigserial NOT NULL,
	id_teacher int8 NOT NULL,
	id_week_day int4 NOT NULL,
	start_time time NOT NULL,
	end_time time NOT NULL,
	is_available bool DEFAULT true NOT NULL,
	created_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	CONSTRAINT teacher_availability_pkey PRIMARY KEY (id_availability),
	CONSTRAINT uk_teacher_day_time UNIQUE (id_teacher, id_week_day, start_time),
	CONSTRAINT fk_availability_teacher FOREIGN KEY (id_teacher) REFERENCES public.teacher(id_teacher),
	CONSTRAINT fk_availability_week_day FOREIGN KEY (id_week_day) REFERENCES public.week_day(id_week_day)
);
CREATE INDEX idx_teacher_availability_day ON public.teacher_availability USING btree (id_week_day);
CREATE INDEX idx_teacher_availability_teacher ON public.teacher_availability USING btree (id_teacher);


-- public.academic_space definition

-- Drop table

-- DROP TABLE public.academic_space;

CREATE TABLE public.academic_space (
	id_academic_space bigserial NOT NULL,
	space_name varchar(100) NOT NULL,
	observation text NULL,
	capacity int4 NOT NULL,
	is_active bool DEFAULT true NULL,
	id_state int8 NOT NULL,
	id_floor int8 NOT NULL,
	id_type_academic_space int8 NOT NULL,
	id_flat int4 NULL,
	CONSTRAINT academic_space_capacity_check CHECK ((capacity >= 0)),
	CONSTRAINT academic_space_pkey PRIMARY KEY (id_academic_space),
	CONSTRAINT fk_space_flat FOREIGN KEY (id_flat) REFERENCES public.flat(id_flat),
	CONSTRAINT fk_space_floor FOREIGN KEY (id_floor) REFERENCES public.floor(id_floor),
	CONSTRAINT fk_space_state FOREIGN KEY (id_state) REFERENCES public.state(id_state),
	CONSTRAINT fk_space_type FOREIGN KEY (id_type_academic_space) REFERENCES public.type_academic_space(id_type_academic_space)
);
CREATE INDEX idx_asp_floor ON public.academic_space USING btree (id_floor);
CREATE INDEX idx_asp_state ON public.academic_space USING btree (id_state);
CREATE INDEX idx_asp_type ON public.academic_space USING btree (id_type_academic_space);


-- public.auth_session definition

-- Drop table

-- DROP TABLE public.auth_session;

CREATE TABLE public.auth_session (
	id_auth_session bigserial NOT NULL,
	"token" text NOT NULL,
	created_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	logout_at timestamp NULL,
	expires_in int4 NULL,
	is_active bool DEFAULT true NULL,
	id_auth_user int8 NOT NULL,
	CONSTRAINT auth_session_pkey PRIMARY KEY (id_auth_session),
	CONSTRAINT fk_session_user FOREIGN KEY (id_auth_user) REFERENCES public.auth_user(id_auth_user)
);


-- public."cycle" definition

-- Drop table

-- DROP TABLE public."cycle";

CREATE TABLE public."cycle" (
	id_cycle serial4 NOT NULL,
	"name" varchar(50) NOT NULL,
	id_professional_school int4 NOT NULL,
	CONSTRAINT cycle_pkey PRIMARY KEY (id_cycle),
	CONSTRAINT fk_cycle_school FOREIGN KEY (id_professional_school) REFERENCES public.professional_school(id_professional_school)
);


-- public.faculty_policy definition

-- Drop table

-- DROP TABLE public.faculty_policy;

CREATE TABLE public.faculty_policy (
	id_faculty_policy bigserial NOT NULL,
	start_time time DEFAULT '07:30:00'::time without time zone NOT NULL,
	end_time time DEFAULT '22:20:00'::time without time zone NOT NULL,
	travel_margin_minutes int4 DEFAULT 5 NOT NULL,
	max_hours_per_day int4 DEFAULT 8 NOT NULL,
	max_consecutive_hours int4 DEFAULT 4 NOT NULL,
	allow_split bool DEFAULT true NOT NULL,
	min_hours_available_margin int4 DEFAULT 2 NOT NULL,
	is_active bool DEFAULT true NULL,
	created_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	updated_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	id_professional_school int4 NULL,
	CONSTRAINT faculty_policy_pkey PRIMARY KEY (id_faculty_policy),
	CONSTRAINT fk_faculty_policy_school FOREIGN KEY (id_professional_school) REFERENCES public.professional_school(id_professional_school)
);


-- public.faculty_work_days definition

-- Drop table

-- DROP TABLE public.faculty_work_days;

CREATE TABLE public.faculty_work_days (
	id_work_day bigserial NOT NULL,
	id_professional_school int4 NULL,
	id_week_day int4 NOT NULL,
	is_work_day bool DEFAULT true NOT NULL,
	id_faculty_policy int8 NULL,
	CONSTRAINT faculty_work_days_pkey PRIMARY KEY (id_work_day),
	CONSTRAINT fk_work_day_day FOREIGN KEY (id_week_day) REFERENCES public.week_day(id_week_day),
	CONSTRAINT fk_work_day_policy FOREIGN KEY (id_faculty_policy) REFERENCES public.faculty_policy(id_faculty_policy),
	CONSTRAINT fk_work_day_school FOREIGN KEY (id_professional_school) REFERENCES public.professional_school(id_professional_school)
);


-- public."groups" definition

-- Drop table

-- DROP TABLE public."groups";

CREATE TABLE public."groups" (
 	id_group bigserial NOT NULL,
 	group_number varchar(10) NOT NULL,
 	capacity int4 NOT NULL,
 	is_active bool DEFAULT true NULL,
 	preferred_shift varchar(20) DEFAULT 'MANANA' NOT NULL,
 	id_cycle int4 NULL,
 	CONSTRAINT groups_capacity_check CHECK ((capacity > 0)),
 	CONSTRAINT groups_pkey PRIMARY KEY (id_group),
 	CONSTRAINT fk_group_cycle FOREIGN KEY (id_cycle) REFERENCES public."cycle"(id_cycle)
);


-- public.resource definition

-- Drop table

-- DROP TABLE public.resource;

CREATE TABLE public.resource (
	id_resource bigserial NOT NULL,
	code varchar(50) NOT NULL,
	stock int4 DEFAULT 0 NOT NULL,
	resource_photo_url text NULL,
	observation text NULL,
	is_active bool DEFAULT true NULL,
	id_resource_type int8 NOT NULL,
	CONSTRAINT resource_code_key UNIQUE (code),
	CONSTRAINT resource_pkey PRIMARY KEY (id_resource),
	CONSTRAINT resource_stock_check CHECK ((stock >= 0)),
	CONSTRAINT fk_resource_type FOREIGN KEY (id_resource_type) REFERENCES public.resource_type(id_resource_type)
);
CREATE INDEX idx_res_type ON public.resource USING btree (id_resource_type);


-- public.resource_assignment definition

-- Drop table

-- DROP TABLE public.resource_assignment;

CREATE TABLE public.resource_assignment (
	id_resource_assignment bigserial NOT NULL,
	is_active bool DEFAULT true NULL,
	id_academic_space int8 NOT NULL,
	id_resource int8 NOT NULL,
	CONSTRAINT resource_assignment_pkey PRIMARY KEY (id_resource_assignment),
	CONSTRAINT fk_res_assign_res FOREIGN KEY (id_resource) REFERENCES public.resource(id_resource),
	CONSTRAINT fk_res_assign_space FOREIGN KEY (id_academic_space) REFERENCES public.academic_space(id_academic_space)
);
CREATE INDEX idx_ra_res ON public.resource_assignment USING btree (id_resource);
CREATE INDEX idx_ra_space ON public.resource_assignment USING btree (id_academic_space);


-- public.schedule definition

-- Drop table

-- DROP TABLE public.schedule;

CREATE TABLE public.schedule (
 	id_schedule bigserial NOT NULL,
 	start_time time NOT NULL,
 	end_time time NOT NULL,
 	is_active bool DEFAULT true NULL,
 	is_locked bool DEFAULT false NOT NULL,
 	status varchar(20) DEFAULT 'BORRADOR' NOT NULL,
 	id_type_hour int8 NULL,
 	id_academic_space int8 NOT NULL,
 	id_week_day int8 NOT NULL,
 	id_course_assignment int8 NOT NULL,
 	CONSTRAINT schedule_pkey PRIMARY KEY (id_schedule),
 	CONSTRAINT fk_sched_day FOREIGN KEY (id_week_day) REFERENCES public.week_day(id_week_day),
 	CONSTRAINT fk_sched_space FOREIGN KEY (id_academic_space) REFERENCES public.academic_space(id_academic_space),
 	CONSTRAINT fk_sched_type_hour FOREIGN KEY (id_type_hour) REFERENCES public.type_hour(id_type_hour),
 	CONSTRAINT fk_sched_assignment FOREIGN KEY (id_course_assignment) REFERENCES public.course_assignment(id_course_assignment)
);
CREATE INDEX idx_sched_day ON public.schedule USING btree (id_week_day);
CREATE INDEX idx_sched_space ON public.schedule USING btree (id_academic_space);
CREATE INDEX idx_sched_ca ON public.schedule USING btree (id_course_assignment);


-- public.schedule_assignment definition

-- Drop table

-- DROP TABLE public.schedule_assignment;

CREATE TABLE public.schedule_assignment (
	id_schedule_assignment bigserial NOT NULL,
	assignment_date date NOT NULL,
	is_active bool DEFAULT true NULL,
	id_schedule int8 NOT NULL,
	id_type_assignment int8 NOT NULL,
	id_user_profile int8 NOT NULL,
	CONSTRAINT schedule_assignment_pkey PRIMARY KEY (id_schedule_assignment),
	CONSTRAINT fk_sa_schedule FOREIGN KEY (id_schedule) REFERENCES public.schedule(id_schedule),
	CONSTRAINT fk_sa_type FOREIGN KEY (id_type_assignment) REFERENCES public.type_assignment(id_type_assignment),
	CONSTRAINT fk_sa_user FOREIGN KEY (id_user_profile) REFERENCES public.user_profile(id_user_profile)
);
CREATE INDEX idx_sa_sched ON public.schedule_assignment USING btree (id_schedule);
CREATE INDEX idx_sa_user ON public.schedule_assignment USING btree (id_user_profile);


-- public.course_assignment definition

-- Drop table

-- DROP TABLE public.course_assignment;

CREATE TABLE public.course_assignment (
	id_course_assignment bigserial NOT NULL,
	is_active bool DEFAULT true NULL,
	id_course int8 NULL,
	id_teacher int8 NULL,
	id_group int8 NULL,
	id_academic_space int8 NULL,
	total_hours int4 DEFAULT 0 NOT NULL,
	assigned_hours int4 DEFAULT 0 NOT NULL,
	is_splittable bool DEFAULT true NOT NULL,
	split_hours int4 DEFAULT 2 NULL,
	priority int4 DEFAULT 1 NOT NULL,
	is_assigned bool DEFAULT false NOT NULL,
	assigned_at timestamp NULL,
	created_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	updated_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	CONSTRAINT course_assignment_pkey PRIMARY KEY (id_course_assignment),
	CONSTRAINT fk_ca_course FOREIGN KEY (id_course) REFERENCES public.courses(id_course),
	CONSTRAINT fk_ca_group FOREIGN KEY (id_group) REFERENCES public."groups"(id_group),
	CONSTRAINT fk_ca_space FOREIGN KEY (id_academic_space) REFERENCES public.academic_space(id_academic_space),
	CONSTRAINT fk_ca_teacher FOREIGN KEY (id_teacher) REFERENCES public.teacher(id_teacher)
);
CREATE INDEX idx_course_assignment_assigned ON public.course_assignment USING btree (is_assigned);
CREATE INDEX idx_course_assignment_course ON public.course_assignment USING btree (id_course);
CREATE INDEX idx_course_assignment_group ON public.course_assignment USING btree (id_group);
CREATE INDEX idx_course_assignment_teacher ON public.course_assignment USING btree (id_teacher);


-- public.incident definition

-- Drop table

-- DROP TABLE public.incident;

CREATE TABLE public.incident (
	id_incident bigserial NOT NULL,
	title varchar(200) NOT NULL,
	description text NULL,
	report_date timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	resolution_date timestamp NULL,
	is_active bool DEFAULT true NULL,
	id_reported_by int8 NOT NULL,
	id_resolved_by int8 NULL,
	id_academic_space int8 NULL,
	id_resource int8 NULL,
	id_severity int8 NOT NULL,
	id_status int8 NOT NULL,
	CONSTRAINT incident_pkey PRIMARY KEY (id_incident),
	CONSTRAINT fk_inc_reported FOREIGN KEY (id_reported_by) REFERENCES public.user_profile(id_user_profile),
	CONSTRAINT fk_inc_resolved FOREIGN KEY (id_resolved_by) REFERENCES public.user_profile(id_user_profile),
	CONSTRAINT fk_inc_resource FOREIGN KEY (id_resource) REFERENCES public.resource(id_resource),
	CONSTRAINT fk_inc_severity FOREIGN KEY (id_severity) REFERENCES public.severity(id_severity),
	CONSTRAINT fk_inc_space FOREIGN KEY (id_academic_space) REFERENCES public.academic_space(id_academic_space),
	CONSTRAINT fk_inc_status FOREIGN KEY (id_status) REFERENCES public.status(id_status)
);
CREATE INDEX idx_inc_reported ON public.incident USING btree (id_reported_by);
CREATE INDEX idx_inc_res ON public.incident USING btree (id_resource);
CREATE INDEX idx_inc_severity ON public.incident USING btree (id_severity);
CREATE INDEX idx_inc_space ON public.incident USING btree (id_academic_space);
CREATE INDEX idx_inc_status ON public.incident USING btree (id_status);


-- public.incident_attachment definition

-- Drop table

-- DROP TABLE public.incident_attachment;

CREATE TABLE public.incident_attachment (
	id_incident_attachment bigserial NOT NULL,
	photo_url text NOT NULL,
	uploaded_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	id_incident int8 NOT NULL,
	CONSTRAINT incident_attachment_pkey PRIMARY KEY (id_incident_attachment),
	CONSTRAINT fk_attach_incident FOREIGN KEY (id_incident) REFERENCES public.incident(id_incident)
);


-- public.schedule_conflict definition

-- Drop table

-- DROP TABLE public.schedule_conflict;

CREATE TABLE public.schedule_conflict (
	id_conflict bigserial NOT NULL,
	id_course_assignment int8 NOT NULL,
	conflict_type varchar(50) NOT NULL,
	conflict_description text NULL,
	attempted_time time NULL,
	attempted_day int4 NULL,
	attempted_space int8 NULL,
	created_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	CONSTRAINT schedule_conflict_pkey PRIMARY KEY (id_conflict),
	CONSTRAINT fk_conflict_assignment FOREIGN KEY (id_course_assignment) REFERENCES public.course_assignment(id_course_assignment)
);
CREATE INDEX idx_schedule_conflict_assignment ON public.schedule_conflict USING btree (id_course_assignment);


CREATE UNIQUE INDEX academic_catalog_pkey ON public.academic_catalog USING btree (id_academic_catalog);

CREATE UNIQUE INDEX academic_space_pkey ON public.academic_space USING btree (id_academic_space);

CREATE INDEX idx_asp_floor ON public.academic_space USING btree (id_floor);

CREATE INDEX idx_asp_state ON public.academic_space USING btree (id_state);

CREATE INDEX idx_asp_type ON public.academic_space USING btree (id_type_academic_space);

CREATE UNIQUE INDEX auth_session_pkey ON public.auth_session USING btree (id_auth_session);

CREATE UNIQUE INDEX auth_user_id_user_profile_key ON public.auth_user USING btree (id_user_profile);

CREATE UNIQUE INDEX auth_user_pkey ON public.auth_user USING btree (id_auth_user);

CREATE UNIQUE INDEX auth_user_username_key ON public.auth_user USING btree (username);

CREATE INDEX idx_auth_user_profile ON public.auth_user USING btree (id_user_profile);

CREATE UNIQUE INDEX auth_user_role_pkey ON public.auth_user_role USING btree (id_auth_user_role);

CREATE INDEX idx_aur_role ON public.auth_user_role USING btree (id_role);

CREATE INDEX idx_aur_user ON public.auth_user_role USING btree (id_auth_user);

CREATE UNIQUE INDEX building_pkey ON public.building USING btree (id_building);

CREATE UNIQUE INDEX category_resource_pkey ON public.category_resource USING btree (id_category_resource);

CREATE UNIQUE INDEX course_assignment_pkey ON public.course_assignment USING btree (id_course_assignment);

CREATE INDEX idx_course_assignment_assigned ON public.course_assignment USING btree (is_assigned);

CREATE INDEX idx_course_assignment_course ON public.course_assignment USING btree (id_course);

CREATE INDEX idx_course_assignment_group ON public.course_assignment USING btree (id_group);

CREATE INDEX idx_course_assignment_teacher ON public.course_assignment USING btree (id_teacher);

CREATE UNIQUE INDEX course_type_pkey ON public.course_type USING btree (id_course_type);

CREATE UNIQUE INDEX courses_code_key ON public.courses USING btree (code);

CREATE UNIQUE INDEX courses_pkey ON public.courses USING btree (id_course);

CREATE INDEX idx_course_code ON public.courses USING btree (code);

CREATE UNIQUE INDEX cycle_pkey ON public.cycle USING btree (id_cycle);

CREATE UNIQUE INDEX faculty_name_key ON public.faculty USING btree (name);

CREATE UNIQUE INDEX faculty_pkey ON public.faculty USING btree (id_faculty);

CREATE UNIQUE INDEX faculty_policy_pkey ON public.faculty_policy USING btree (id_faculty_policy);

CREATE UNIQUE INDEX faculty_work_days_pkey ON public.faculty_work_days USING btree (id_work_day);

CREATE UNIQUE INDEX flat_pkey ON public.flat USING btree (id_flat);

CREATE UNIQUE INDEX floor_pkey ON public.floor USING btree (id_floor);

CREATE INDEX idx_floor_building ON public.floor USING btree (id_building);

CREATE UNIQUE INDEX generation_log_pkey ON public.generation_log USING btree (id_log);

CREATE UNIQUE INDEX groups_pkey ON public.groups USING btree (id_group);

CREATE INDEX idx_inc_reported ON public.incident USING btree (id_reported_by);

CREATE INDEX idx_inc_res ON public.incident USING btree (id_resource);

CREATE INDEX idx_inc_severity ON public.incident USING btree (id_severity);

CREATE INDEX idx_inc_space ON public.incident USING btree (id_academic_space);

CREATE INDEX idx_inc_status ON public.incident USING btree (id_status);

CREATE UNIQUE INDEX incident_pkey ON public.incident USING btree (id_incident);

CREATE UNIQUE INDEX incident_attachment_pkey ON public.incident_attachment USING btree (id_incident_attachment);

CREATE UNIQUE INDEX plan_pkey ON public.plan USING btree (id_plan);

CREATE UNIQUE INDEX professional_school_pkey ON public.professional_school USING btree (id_professional_school);

CREATE UNIQUE INDEX refresh_token_pkey ON public.refresh_token USING btree (id_refresh_token);

CREATE INDEX idx_res_type ON public.resource USING btree (id_resource_type);

CREATE UNIQUE INDEX resource_code_key ON public.resource USING btree (code);

CREATE UNIQUE INDEX resource_pkey ON public.resource USING btree (id_resource);

CREATE INDEX idx_ra_res ON public.resource_assignment USING btree (id_resource);

CREATE INDEX idx_ra_space ON public.resource_assignment USING btree (id_academic_space);

CREATE UNIQUE INDEX resource_assignment_pkey ON public.resource_assignment USING btree (id_resource_assignment);

CREATE INDEX idx_rt_category ON public.resource_type USING btree (id_category_resource);

CREATE UNIQUE INDEX resource_type_pkey ON public.resource_type USING btree (id_resource_type);

CREATE UNIQUE INDEX role_name_key ON public.role USING btree (name);

CREATE UNIQUE INDEX role_pkey ON public.role USING btree (id_role);

CREATE INDEX idx_sched_day ON public.schedule USING btree (id_week_day);

CREATE INDEX idx_sched_space ON public.schedule USING btree (id_academic_space);

CREATE UNIQUE INDEX schedule_pkey ON public.schedule USING btree (id_schedule);

CREATE INDEX idx_sa_sched ON public.schedule_assignment USING btree (id_schedule);

CREATE INDEX idx_sa_user ON public.schedule_assignment USING btree (id_user_profile);

CREATE UNIQUE INDEX schedule_assignment_pkey ON public.schedule_assignment USING btree (id_schedule_assignment);

CREATE INDEX idx_schedule_conflict_assignment ON public.schedule_conflict USING btree (id_course_assignment);

CREATE UNIQUE INDEX schedule_conflict_pkey ON public.schedule_conflict USING btree (id_conflict);

CREATE UNIQUE INDEX severity_pkey ON public.severity USING btree (id_severity);

CREATE UNIQUE INDEX state_pkey ON public.state USING btree (id_state);

CREATE UNIQUE INDEX status_pkey ON public.status USING btree (id_status);

CREATE UNIQUE INDEX teacher_email_key ON public.teacher USING btree (email);

CREATE UNIQUE INDEX teacher_pkey ON public.teacher USING btree (id_teacher);

CREATE INDEX idx_teacher_availability_day ON public.teacher_availability USING btree (id_week_day);

CREATE INDEX idx_teacher_availability_teacher ON public.teacher_availability USING btree (id_teacher);

CREATE UNIQUE INDEX teacher_availability_pkey ON public.teacher_availability USING btree (id_availability);

CREATE UNIQUE INDEX uk_teacher_day_time ON public.teacher_availability USING btree (id_teacher, id_week_day, start_time);

CREATE UNIQUE INDEX type_academic_space_pkey ON public.type_academic_space USING btree (id_type_academic_space);

CREATE UNIQUE INDEX type_assignment_pkey ON public.type_assignment USING btree (id_type_assignment);

CREATE UNIQUE INDEX type_hour_pkey ON public.type_hour USING btree (id_type_hour);

CREATE INDEX idx_user_email_active ON public.user_profile USING btree (email) WHERE (is_active = true);

CREATE UNIQUE INDEX user_profile_email_key ON public.user_profile USING btree (email);

CREATE UNIQUE INDEX user_profile_pkey ON public.user_profile USING btree (id_user_profile);

CREATE UNIQUE INDEX week_day_pkey ON public.week_day USING btree (id_week_day);
