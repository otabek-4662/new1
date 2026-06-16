package dao;

import model.Student;
import java.util.List;

/**
 * DAO Interface (Data Access Object Pattern)
 * 
 * TUSHUNCHASI:
 * Database bilan ishlash uchun standart CRUD metodlarini belgilash.
 * 
 * OOP - ABSTRACTION:
 * Interface orqali "nima qilish kerak" ni belgilaymiz,
 * "qanday qilish kerak" ni esa implementation class hal qiladi.
 * 
 * VAZIFASI:
 * - CRUD amallarini standartlashtirish
 * - Business logic va database logikani ajratish
 */
public interface StudentDAO {

    // CREATE - Yangi student qo'shish (INSERT)
    void addStudent(Student student);

    // READ - Barcha studentlarni olish (SELECT)
    List<Student> getAllStudents();

    // READ - ID bo'yicha bitta studentni olish (SELECT WHERE)
    Student getStudentById(int id);

    // UPDATE - Student ma'lumotlarini yangilash (UPDATE)
    void updateStudent(Student student);

    // DELETE - Studentni o'chirish (DELETE)
    void deleteStudent(int id);

    // SEARCH - Ism bo'yicha qidirish (SELECT WHERE LIKE)
    List<Student> searchByName(String name);
}
