-- Agregar columna id_faculty_policy a faculty_work_days
ALTER TABLE faculty_work_days ADD COLUMN id_faculty_policy bigint;

-- Agregar foreign key
ALTER TABLE faculty_work_days ADD CONSTRAINT fk_work_day_policy 
    FOREIGN KEY (id_faculty_policy) REFERENCES faculty_policy(id_faculty_policy);