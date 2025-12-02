-- =====================================
-- Roles
-- =====================================
INSERT INTO roles (id, name) VALUES (1, 'ROLE_ADMIN');
INSERT INTO roles (id, name) VALUES (2, 'ROLE_DOCTOR');
INSERT INTO roles (id, name) VALUES (3, 'ROLE_PATIENT');

-- =====================================
-- Users
-- =====================================
INSERT INTO users (id, username, password, role_id) VALUES (1, 'admin', '$2a$10$abcdef...', 1); -- password encoded
INSERT INTO users (id, username, password, role_id) VALUES (2, 'doctor1', '$2a$10$abcdef...', 2);
INSERT INTO users (id, username, password, role_id) VALUES (3, 'patient1', '$2a$10$abcdef...', 3);

-- =====================================
-- Doctors
-- =====================================
INSERT INTO doctors (id, name, specialization, experience, user_id) 
VALUES (1, 'Dr. John Smith', 'Cardiology', 10, 2);

-- =====================================
-- Patients
-- =====================================
INSERT INTO patients (id, name, email, phone, dob) 
VALUES (1, 'Alice Johnson', 'alice@example.com', '9876543210', '1990-05-12');

-- =====================================
-- Appointments
-- =====================================
INSERT INTO appointments (id, date, time, status, patient_id, doctor_id)
VALUES (1, '2025-12-05', '10:00', 'BOOKED', 1, 1);

-- =====================================
-- Medical Records
-- =====================================
INSERT INTO medical_records (id, diagnosis, medications, lab_results, record_date, patient_id)
VALUES (1, 'Hypertension', 'Amlodipine 5mg', 'BP: 150/90', '2025-12-01', 1);

-- =====================================
-- Prescriptions
-- =====================================
INSERT INTO prescriptions (id, medication, dosage, instructions, patient_id, doctor_id)
VALUES (1, 'Amlodipine', '5mg daily', 'Take in morning', 1, 1);

-- =====================================
-- Telemedicine Sessions
-- =====================================
INSERT INTO telemedicine_sessions (id, room_id, start_time, end_time, active, patient_id, doctor_id) 
VALUES (1, 'ROOM1234', '2025-12-02 10:00:00', '2025-12-02 10:30:00', TRUE, 1, 1);
