package main;

import connection.DatabaseConnection;
import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;

import java.util.List;

/**
 * Main Class - Dasturning asosiy sinfi
 * 
 * Bu yerda barcha CRUD amallarini namoyish qilamiz:
 * 1. INSERT - Yangi studentlar qo'shish
 * 2. SELECT - Barcha studentlarni ko'rish
 * 3. SELECT WHERE - ID bo'yicha qidirish
 * 4. UPDATE - Ma'lumotlarni yangilash
 * 5. DELETE - Ma'lumotlarni o'chirish
 * 6. SEARCH - Ism bo'yicha qidirish
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║   JAVA + POSTGRESQL CRUD LOYIHASI                   ║");
        System.out.println("║   Student Management System                         ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();

        // DAO obyektini yaratish (OOP + DAO Pattern)
        StudentDAO studentDAO = new StudentDAOImpl();

        // ============================================================
        // 1. INSERT - Yangi studentlar qo'shish
        // ============================================================
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📝 1. INSERT - Yangi studentlar qo'shish");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Student student1 = new Student("Ali", "Valiyev", 20, "ali@gmail.com", "Java Backend");
        Student student2 = new Student("Zarina", "Karimova", 22, "zarina@gmail.com", "Frontend");
        Student student3 = new Student("Jasur", "Toshmatov", 21, "jasur@gmail.com", "Full Stack");
        Student student4 = new Student("Nilufar", "Ahmedova", 19, "nilufar@gmail.com", "Data Science");

        studentDAO.addStudent(student1);
        studentDAO.addStudent(student2);
        studentDAO.addStudent(student3);
        studentDAO.addStudent(student4);
        System.out.println();

        // ============================================================
        // 2. SELECT - Barcha studentlarni ko'rish
        // ============================================================
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📋 2. SELECT - Barcha studentlar ro'yxati");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        List<Student> allStudents = studentDAO.getAllStudents();
        if (allStudents.isEmpty()) {
            System.out.println("   Studentlar topilmadi.");
        } else {
            for (Student s : allStudents) {
                System.out.println("   " + s);
            }
        }
        System.out.println();

        // ============================================================
        // 3. SELECT WHERE - ID bo'yicha qidirish
        // ============================================================
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🔍 3. SELECT WHERE - ID bo'yicha qidirish (ID=2)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Student foundStudent = studentDAO.getStudentById(2);
        if (foundStudent != null) {
            System.out.println("   Topildi: " + foundStudent);
        }
        System.out.println();

        // ============================================================
        // 4. UPDATE - Student ma'lumotlarini yangilash
        // ============================================================
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("✏️  4. UPDATE - Student ma'lumotlarini yangilash (ID=1)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Student updateStudent = new Student(1, "Ali", "Valiyev", 21, "ali.valiyev@gmail.com", "Java Full Stack");
        studentDAO.updateStudent(updateStudent);

        // Yangilangan ma'lumotni ko'rish
        Student updated = studentDAO.getStudentById(1);
        if (updated != null) {
            System.out.println("   Yangilangan: " + updated);
        }
        System.out.println();

        // ============================================================
        // 5. DELETE - Studentni o'chirish
        // ============================================================
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🗑️  5. DELETE - Studentni o'chirish (ID=4)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        studentDAO.deleteStudent(4);
        System.out.println();

        // ============================================================
        // 6. SEARCH - Ism bo'yicha qidirish
        // ============================================================
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🔎 6. SEARCH - Ism bo'yicha qidirish ('ali')");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        List<Student> searchResults = studentDAO.searchByName("ali");
        if (searchResults.isEmpty()) {
            System.out.println("   Natija topilmadi.");
        } else {
            for (Student s : searchResults) {
                System.out.println("   " + s);
            }
        }
        System.out.println();

        // ============================================================
        // YAKUNIY RO'YXAT
        // ============================================================
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📋 YAKUNIY RO'YXAT - Barcha qolgan studentlar");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        List<Student> finalList = studentDAO.getAllStudents();
        for (Student s : finalList) {
            System.out.println("   " + s);
        }
        System.out.println();

        // ===== ULANISHNI YOPISH =====
        DatabaseConnection.closeConnection();

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║   ✅ Dastur muvaffaqiyatli yakunlandi!              ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }
}
