package model;

/**
 * Student Entity Class
 * 
 * OOP ASOSLARI:
 * 1. Encapsulation - barcha fieldlar private, getter/setter orqali foydalaniladi
 * 2. Constructor - obyekt yaratishda boshlang'ich qiymat berish
 * 3. toString() - Polymorphism (method overriding)
 */
public class Student {

    // ===== ENCAPSULATION: Private fieldlar =====
    private int id;
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String course;

    // ===== CONSTRUCTORS =====

    // Default constructor
    public Student() {
    }

    // Constructor without id (INSERT uchun)
    public Student(String firstName, String lastName, int age, String email, String course) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.course = course;
    }

    // Full constructor (SELECT uchun)
    public Student(int id, String firstName, String lastName, int age, String email, String course) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.course = course;
    }

    // ===== GETTERS & SETTERS (Encapsulation) =====

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age < 150) {  // Validation
            this.age = age;
        } else {
            System.out.println("Noto'g'ri yosh kiritildi!");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // ===== POLYMORPHISM: toString() method overriding =====
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", course='" + course + '\'' +
                '}';
    }
}
