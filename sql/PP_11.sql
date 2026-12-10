CREATE DATABASE IF NOT EXISTS PP_11;
USE PP_11;

DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS departement;

CREATE TABLE departement (
    id   INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE student (
    id            VARCHAR(20) PRIMARY KEY,
    first_name    VARCHAR(100) NOT NULL,
    last_name     VARCHAR(100),
    address       TEXT,
    department_id INT NOT NULL,
    CONSTRAINT fk_student_departement
        FOREIGN KEY (department_id) REFERENCES departement(id)
);

INSERT INTO departement (id, name) VALUES
(1, 'Ekonomi'),
(2, 'Sains dan Teknologi'),
(3, 'Bahasa China');

INSERT INTO student (id, first_name, last_name, address, department_id) VALUES
('202001001', 'John',    'Doe',    NULL, 1),
('202001002', 'Susan',   'Bones',  NULL, 1),
('202002001', 'Felix',   NULL,     NULL, 2),
('202002002', 'Richard', 'Max',    NULL, 2),
('202002003', 'Ronald',  'Parmen', NULL, 3);
