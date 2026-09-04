package main.java.ClassesandInheritance.class_problems;

public class student {

    String name;

    public student(String name) {
        this.name = name;
    }

    static {
        String collegeName = "SRMIST";
        String academicYear = "2026-2027";

        System.out.println("College name: " + collegeName);
        System.out.println("Academic year: " + academicYear);
    }

    public static void main(String[] args) {

        String[] names = {"Ravi", "Meera", "Karthik", "Divya", "Anitha"};

        for (String name : names) {
            new student(name);
        }
    }
}