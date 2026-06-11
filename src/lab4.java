// =====================================================
// Лабораторна робота №4. Варіант 15
// Тема: Викладачі й студенти університету
// Зв'язки: асоціація, композиція, агрегація
// Класи: inner, static nested, локальні
// =====================================================

import java.util.ArrayList;
import java.util.List;

// ── Головний клас: Університет (містить inner та static nested класи)
class University {

    private String name;

    // КОМПОЗИЦІЯ — Кафедра існує лише всередині Університету
    private List<Department> departments = new ArrayList<>();

    public University(String name) {
        this.name = name;
    }

    public void addDepartment(Department d) {
        departments.add(d);
    }

    public void printInfo() {
        System.out.println("Університет: " + name);
        for (Department d : departments) {
            d.printInfo();
        }
    }

    // ── STATIC NESTED клас: Адреса університету
    static class Address {
        String city;
        String street;

        Address(String city, String street) {
            this.city = city;
            this.street = street;
        }

        void printAddress() {
            System.out.println("  Адреса: м." + city + ", вул." + street);
        }
    }

    // ── INNER клас: Ректор (має доступ до поля name зовнішнього класу)
    class Rector {
        private String fullName;

        Rector(String fullName) {
            this.fullName = fullName;
        }

        void printInfo() {
            // звертається до поля зовнішнього класу University.this.name
            System.out.println("  Ректор університету \"" + University.this.name
                    + "\": " + fullName);
        }
    }
}

// ── Клас Кафедра
class Department {
    private String name;

    // АГРЕГАЦІЯ — викладачі можуть існувати без кафедри
    private List<Teacher> teachers = new ArrayList<>();

    // АГРЕГАЦІЯ — студенти можуть існувати без кафедри
    private List<Student> students = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public void addTeacher(Teacher t) {
        teachers.add(t);
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void printInfo() {
        System.out.println("\n  Кафедра: " + name);
        System.out.println("  Викладачі:");
        for (Teacher t : teachers) t.printInfo();
        System.out.println("  Студенти:");
        for (Student s : students) s.printInfo();
    }
}

// ── Клас Людина (базовий)
class Person {
    protected String fullName;
    protected int age;

    Person(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }
}

// ── Клас Викладач (АСОЦІАЦІЯ зі студентами через метод grade)
class Teacher extends Person {

    private String subject;

    // КОМПОЗИЦІЯ — Розклад існує лише у викладача
    private Schedule schedule;

    Teacher(String fullName, int age, String subject) {
        super(fullName, age);
        this.subject = subject;
        this.schedule = new Schedule("Пн 9:00", "Ср 11:00");
    }

    // АСОЦІАЦІЯ — викладач виставляє оцінку студенту
    public void grade(Student student, int mark) {
        System.out.println("    " + fullName + " виставляє оцінку "
                + mark + " студенту " + student.fullName);
    }

    public void printInfo() {
        System.out.println("    Викладач: " + fullName
                + ", предмет: " + subject
                + ", вік: " + age);
        schedule.print();
    }

    // ── INNER клас: Розклад викладача (має доступ до subject)
    class Schedule {
        private String day1;
        private String day2;

        Schedule(String day1, String day2) {
            this.day1 = day1;
            this.day2 = day2;
        }

        void print() {
            System.out.println("      Розклад (" + subject + "): "
                    + day1 + ", " + day2);
        }
    }
}

// ── Клас Студент
class Student extends Person {

    private String group;
    private double gpa;

    Student(String fullName, int age, String group, double gpa) {
        super(fullName, age);
        this.group = group;
        this.gpa = gpa;
    }

    public void printInfo() {
        // ЛОКАЛЬНИЙ КЛАС всередині методу
        class GradeStatus {
            String status(double gpa) {
                if (gpa >= 90) return "Відмінник";
                else if (gpa >= 75) return "Хорошист";
                else return "Задовільно";
            }
        }

        GradeStatus gs = new GradeStatus();
        System.out.println("    Студент: " + fullName
                + ", група: " + group
                + ", вік: " + age
                + ", середній бал: " + gpa
                + " [" + gs.status(gpa) + "]");
    }
}

// ── Головний клас
public class lab4 {
    public static void main(String[] args) {

        // Університет
        University uni = new University("ТНТУ ім. І. Пулюя");

        // Static nested клас
        University.Address addr = new University.Address("Тернопіль", "Руська 56");
        addr.printAddress();

        // Inner клас (Ректор)
        University.Rector rector = uni.new Rector("Ясній Петро Васильович");
        rector.printInfo();

        // Кафедра (КОМПОЗИЦІЯ з університетом)
        Department dept = new Department("Комп'ютерних наук");
        uni.addDepartment(dept);

        // Викладачі (АГРЕГАЦІЯ з кафедрою)
        Teacher t1 = new Teacher("Луцків Андрій", 45, "Програмування Java");
        Teacher t2 = new Teacher("Петрик Оксана", 38, "Бази даних");
        dept.addTeacher(t1);
        dept.addTeacher(t2);

        // Студенти (АГРЕГАЦІЯ з кафедрою)
        Student s1 = new Student("Марчук Олександр", 20, "СІ-21", 92.5);
        Student s2 = new Student("Вощина Олександр", 21, "СІ-21", 78.0);
        Student s3 = new Student("Іваненко Марія", 19, "СІ-22", 65.5);
        dept.addStudent(s1);
        dept.addStudent(s2);
        dept.addStudent(s3);

        // Вивід інформації
        System.out.println();
        uni.printInfo();

        // АСОЦІАЦІЯ — викладач виставляє оцінки студентам
        System.out.println("\n  Виставлення оцінок:");
        t1.grade(s1, 95);
        t1.grade(s2, 80);
        t2.grade(s3, 70);
    }
}
