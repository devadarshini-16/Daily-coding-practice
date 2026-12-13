import java.util.*;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + " - " + name;
    }
}

public class ComparatorExample {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(103, "Kavi"));
        list.add(new Student(101, "Arun"));
        list.add(new Student(102, "Bala"));

        Comparator<Student> comp = (s1, s2) ->
                s1.name.compareTo(s2.name);

        Collections.sort(list, comp);

        System.out.println(list);
    }
}