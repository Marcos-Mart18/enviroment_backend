-- Agregar columna id_professional_school a faculty_policy
ALTER TABLE faculty_policy ADD COLUMN id_professional_school int;

-- Agregar foreign key
ALTER TABLE faculty_policy ADD CONSTRAINT fk_faculty_policy_school 
    FOREIGN KEY (id_professional_school) REFERENCES professional_school(id_professional_school);