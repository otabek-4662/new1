# Java + PostgreSQL CRUD Loyihasi

## Student Management System

Bu loyiha Java OOP va PostgreSQL asosida yaratilgan to'liq CRUD tizimi.
Barcha 9 ta mavzu qamrab olingan.

---

## Loyiha Tuzilishi

```
java-postgresql-crud/
├── src/
│   ├── model/
│   │   └── Student.java              ← OOP (Encapsulation, Constructor, Polymorphism)
│   ├── connection/
│   │   └── DatabaseConnection.java   ← JDBC Connection (Singleton Pattern)
│   ├── dao/
│   │   ├── StudentDAO.java           ← DAO Pattern (Interface - Abstraction)
│   │   └── StudentDAOImpl.java       ← CRUD + PreparedStatement
│   └── main/
│       └── Main.java                 ← Asosiy dastur (barcha amallar)
├── database/
│   └── create_database.sql           ← PostgreSQL jadval yaratish
└── README.md
```

---

## Qamrab Olingan 9 Mavzu

| # | Mavzu | Fayl |
|---|-------|------|
| 1 | Java OOP | Student.java (Encapsulation, Constructor, toString) |
| 2 | PostgreSQL asoslari | create_database.sql |
| 3 | JDBC Connection | DatabaseConnection.java |
| 4 | INSERT | StudentDAOImpl.java → addStudent() |
| 5 | SELECT | StudentDAOImpl.java → getAllStudents(), getStudentById() |
| 6 | UPDATE | StudentDAOImpl.java → updateStudent() |
| 7 | DELETE | StudentDAOImpl.java → deleteStudent() |
| 8 | PreparedStatement | Barcha DAO metodlarida ishlatilgan |
| 9 | DAO Pattern | StudentDAO (interface) + StudentDAOImpl (implementation) |

---

## Ishga Tushirish Bosqichlari

### 1-qadam: PostgreSQL o'rnatish
PostgreSQL ni rasmiy saytdan yuklab o'rnating: https://www.postgresql.org/download/

### 2-qadam: Database yaratish
```sql
CREATE DATABASE student_db;
```
Keyin `database/create_database.sql` faylini to'liq bajaring.

### 3-qadam: JDBC Driver yuklab olish
PostgreSQL JDBC Driver: https://jdbc.postgresql.org/download/

### 4-qadam: Konfiguratsiya
`DatabaseConnection.java` faylida o'z ma'lumotlaringizni kiriting:
```java
private static final String URL = "jdbc:postgresql://localhost:5432/student_db";
private static final String USERNAME = "postgres";
private static final String PASSWORD = "your_password";
```

### 5-qadam: Compile va Run
```bash
javac -cp .:postgresql-42.x.x.jar src/**/*.java
java -cp .:postgresql-42.x.x.jar:src main.Main
```

---

## OOP Tushuntirishlari

### Encapsulation
```java
private String firstName;
public String getFirstName() { return firstName; }
public void setAge(int age) {
    if (age > 0 && age < 150) this.age = age;
}
```

### Inheritance & Polymorphism
```java
public interface StudentDAO {
    void addStudent(Student student);
}
public class StudentDAOImpl implements StudentDAO {
    @Override
    public void addStudent(Student student) { ... }
}
```

### DAO Pattern
```
Main.java → StudentDAO (interface) → StudentDAOImpl → Database
```

---

## PreparedStatement va SQL Injection

### Xavfli usul (HECH QACHON ISHLATMANG):
```java
String sql = "SELECT * FROM students WHERE id = " + userInput;
```

### Xavfsiz usul (DOIM ISHLATILSIN):
```java
String sql = "SELECT * FROM students WHERE id = ?";
PreparedStatement pstmt = connection.prepareStatement(sql);
pstmt.setInt(1, userInput);
```

---

## Muallif
Java Backend darslik loyihasi - O'zbek tili
