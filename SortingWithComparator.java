import java.util.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

public class SortStudentsByMarks {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Arun", 85));
        students.add(new Student("Bala", 72));
        students.add(new Student("Divya", 95));
        students.add(new Student("Kavi", 80));

        Collections.sort(students,
            (s1, s2) -> s2.marks - s1.marks);

        System.out.println("Students sorted by marks:");

        for (Student s : students) {
            System.out.println(s);
        }
    }
}