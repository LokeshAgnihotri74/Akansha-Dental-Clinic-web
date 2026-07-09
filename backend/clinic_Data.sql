CREATE DATABASE IF NOT EXISTS akansha_dental_db;
USE akansha_dental_db;

-- 1. Appointments Table (Based on 'Book An Appointment' Form)
CREATE TABLE IF NOT EXISTS appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL,
    appointment_date DATE NOT NULL,
    checkup_type VARCHAR(50) NOT NULL, -- Dental Checkup, Teeth Whitening, Root Canal Therapy
    appointment_time TIME NOT NULL,
    source_info VARCHAR(50),           -- Google, Social Media, Friend/Family
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Feedback Table (Based on 'Patient Ratings' Footer)
CREATE TABLE IF NOT EXISTS feedback (
    id INT AUTO_INCREMENT PRIMARY KEY,
    visit_type VARCHAR(100),            -- Excellent Treatment, Very Clean Clinic, etc.
    rating INT CHECK (rating BETWEEN 1 AND 5), -- Star counts (1-5)
    suggestions TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);