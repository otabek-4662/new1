-- ╔══════════════════════════════════════════════════════╗
-- ║   POSTGRESQL DATABASE YARATISH                       ║
-- ║   Student Management System                          ║
-- ╚══════════════════════════════════════════════════════╝

-- ============================================================
-- 1. DATABASE YARATISH
-- ============================================================
-- Avval PostgreSQL ga ulaning va quyidagi buyruqni bajaring:

CREATE DATABASE student_db;

-- Keyin student_db ga ulaning:
-- \c student_db

-- ============================================================
-- 2. TABLE (JADVAL) YARATISH
-- ============================================================

CREATE TABLE students (
    id SERIAL PRIMARY KEY,           -- Auto-increment ID
    first_name VARCHAR(50) NOT NULL, -- Ism (bo'sh bo'lmasligi kerak)
    last_name VARCHAR(50) NOT NULL,  -- Familiya
    age INTEGER CHECK (age > 0),     -- Yosh (0 dan katta)
    email VARCHAR(100) UNIQUE,       -- Email (takrorlanmas)
    course VARCHAR(100),             -- Kurs nomi
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP  -- Yaratilgan vaqt
);

-- ============================================================
-- 3. NAMUNA MA'LUMOTLAR (TEST UCHUN)
-- ============================================================

-- Agar Main.java orqali emas, to'g'ridan-to'g'ri SQL orqali
-- ma'lumot qo'shmoqchi bo'lsangiz:

-- INSERT INTO students (first_name, last_name, age, email, course)
-- VALUES ('Ali', 'Valiyev', 20, 'ali@gmail.com', 'Java Backend');

-- INSERT INTO students (first_name, last_name, age, email, course)
-- VALUES ('Zarina', 'Karimova', 22, 'zarina@gmail.com', 'Frontend');

-- ============================================================
-- 4. FOYDALI SQL BUYRUQLAR
-- ============================================================

-- Barcha studentlarni ko'rish:
-- SELECT * FROM students;

-- ID bo'yicha qidirish:
-- SELECT * FROM students WHERE id = 1;

-- Ism bo'yicha qidirish (case-insensitive):
-- SELECT * FROM students WHERE first_name ILIKE '%ali%';

-- Ma'lumotni yangilash:
-- UPDATE students SET age = 21, email = 'ali.new@gmail.com' WHERE id = 1;

-- Ma'lumotni o'chirish:
-- DELETE FROM students WHERE id = 1;

-- Jadvalni tozalash (barcha ma'lumotlarni o'chirish):
-- TRUNCATE TABLE students RESTART IDENTITY;

-- Jadvalni o'chirish:
-- DROP TABLE students;

-- Database ni o'chirish:
-- DROP DATABASE student_db;
