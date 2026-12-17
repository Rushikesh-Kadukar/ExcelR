package Collections;

import java.util.*;

class Student {
    int age;
    String name;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

// Comparator for name
class NameComparator implements Comparator<Student> {

    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

// Comparator for age
class AgeComparator implements Comparator<Student> {

    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.age, s2.age);
    }
}

class Main {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student("Rahul", 22));
        list.add(new Student("Amit", 20));
        list.add(new Student("Rohit", 21));

        // Sort by name
        Collections.sort(list, new NameComparator());

        for (Student s : list) {
            System.out.println(s.name);
        }

        // Sort by age
        Collections.sort(list, new AgeComparator());

        for (Student s : list) {
            System.out.println(s.name + " " + s.age);
        }
    }
}
