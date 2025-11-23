import java.util.*;

abstract class Person {
    String name, email;
    Person(String name, String email) {
        this.name = name;
        this.email = email;
    }
    abstract void displayInfo();
}

class Student extends Person {
    int rollNo;
    String course, grade;
    double marks;

    Student(int rollNo, String name, String email, String course, double marks, String grade) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        this.grade = grade;
    }

    void displayInfo() {
        System.out.println("Roll No: " + rollNo + " | Name: " + name + " | Email: " + email + 
                           " | Course: " + course + " | Marks: " + marks + " | Grade: " + grade);
    }

    void displayInfo(String note) {
        System.out.println("Roll No: " + rollNo + " | Name: " + name + " | Course: " + course + " | Note: " + note);
    }
}

interface RecordActions {
    void addStudent(Student s);
    void deleteStudent(int rollNo);
    void updateStudent(int rollNo, String course, double marks, String grade);
    Student searchStudent(int rollNo);
    void viewAllStudents();
}

class StudentManager implements RecordActions {
    Map<Integer, Student> data = new HashMap<>();
    public void addStudent(Student s) {
        if (data.containsKey(s.rollNo)) System.out.println("Duplicate roll no!\n");
        else { data.put(s.rollNo, s); System.out.println("Added.\n"); }
    }
    public void deleteStudent(int rollNo) {
        if (data.remove(rollNo) != null) System.out.println("Deleted.\n");
        else System.out.println("Not found.\n");
    }
    public void updateStudent(int rollNo, String course, double marks, String grade) {
        Student s = data.get(rollNo);
        if (s != null) { s.course = course; s.marks = marks; s.grade = grade; System.out.println("Updated.\n"); }
        else System.out.println("Not found.\n");
    }
    public Student searchStudent(int rollNo) { return data.get(rollNo); }
    public void viewAllStudents() {
        if (data.isEmpty()) System.out.println("No students.\n");
        else for (Student s : data.values()) s.displayInfo();
    }
}

final class FinalNote {
    final void show() { System.out.println("This is a final method in a final class.\n"); }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        StudentManager m = new StudentManager();
        Student s1 = new Student(101, "Ankit", "ankit@mail.com", "B.Tech", 85.5, "A");
        Student s2 = new Student(102, "Riya", "riya@mail.com", "M.Tech", 90.2, "A+");
        m.addStudent(s1);
        m.addStudent(s2);
        m.addStudent(s1);
        m.viewAllStudents();
        m.updateStudent(101, "B.Tech CSE", 88, "A+");
        Student found = m.searchStudent(101);
        if (found != null) found.displayInfo("Record Updated");
        m.deleteStudent(102);
        m.viewAllStudents();
        new FinalNote().show();
        Person p = new Student(103, "Aman", "aman@mail.com", "BCA", 75, "B");
        p.displayInfo();
    }
}
