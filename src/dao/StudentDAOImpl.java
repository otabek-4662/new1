package dao;

import connection.DatabaseConnection;
import model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO Implementation Class
 * 
 * TUSHUNCHASI:
 * StudentDAO interface ni implement qiladi.
 * Barcha SQL so'rovlar shu yerda yoziladi.
 * 
 * PREPAREDSTATEMENT ISHLATILADI:
 * - SQL Injection dan himoyalash
 * - Parametrli so'rovlar
 * - Xavfsiz va samarali
 * 
 * OOP - INHERITANCE & POLYMORPHISM:
 * - Interface ni implement qilish (Inheritance)
 * - Metodlarni real kodda yozish (Polymorphism)
 */
public class StudentDAOImpl implements StudentDAO {

    private Connection connection;

    // Constructor - ulanishni olish
    public StudentDAOImpl() {
        this.connection = DatabaseConnection.getConnection();
    }

    // ============================================================
    // 1. INSERT - Yangi student qo'shish
    // ============================================================
    @Override
    public void addStudent(Student student) {
        String sql = "INSERT INTO students (first_name, last_name, age, email, course) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {

            // Parametrlarni o'rnatish (? o'rniga qiymat berish)
            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setInt(3, student.getAge());
            pstmt.setString(4, student.getEmail());
            pstmt.setString(5, student.getCourse());

            // So'rovni bajarish
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Student muvaffaqiyatli qo'shildi: " + student.getFirstName());
            }

        } catch (SQLException e) {
            System.out.println("❌ Student qo'shishda xatolik!");
            e.printStackTrace();
        }
    }

    // ============================================================
    // 2. SELECT - Barcha studentlarni olish
    // ============================================================
    @Override
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id";

        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            // Natijalarni o'qish
            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("course")
                );
                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("❌ Studentlarni olishda xatolik!");
            e.printStackTrace();
        }

        return students;
    }

    // ============================================================
    // 3. SELECT WHERE - ID bo'yicha studentni olish
    // ============================================================
    @Override
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        Student student = null;

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                student = new Student(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("course")
                );
            } else {
                System.out.println("⚠️ ID=" + id + " bo'lgan student topilmadi!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Studentni qidirishda xatolik!");
            e.printStackTrace();
        }

        return student;
    }

    // ============================================================
    // 4. UPDATE - Student ma'lumotlarini yangilash
    // ============================================================
    @Override
    public void updateStudent(Student student) {
        String sql = "UPDATE students SET first_name = ?, last_name = ?, age = ?, email = ?, course = ? WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setInt(3, student.getAge());
            pstmt.setString(4, student.getEmail());
            pstmt.setString(5, student.getCourse());
            pstmt.setInt(6, student.getId());

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Student muvaffaqiyatli yangilandi: ID=" + student.getId());
            } else {
                System.out.println("⚠️ ID=" + student.getId() + " bo'lgan student topilmadi!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Studentni yangilashda xatolik!");
            e.printStackTrace();
        }
    }

    // ============================================================
    // 5. DELETE - Studentni o'chirish
    // ============================================================
    @Override
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Student muvaffaqiyatli o'chirildi: ID=" + id);
            } else {
                System.out.println("⚠️ ID=" + id + " bo'lgan student topilmadi!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Studentni o'chirishda xatolik!");
            e.printStackTrace();
        }
    }

    // ============================================================
    // 6. SEARCH - Ism bo'yicha qidirish (LIKE operatori)
    // ============================================================
    @Override
    public List<Student> searchByName(String name) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE first_name ILIKE ? OR last_name ILIKE ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {

            String searchPattern = "%" + name + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("course")
                );
                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("❌ Qidirishda xatolik!");
            e.printStackTrace();
        }

        return students;
    }
}
