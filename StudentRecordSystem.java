import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Student Record System - a small Java console application.
 * Add, list, search and remove student records, with average marks.
 *
 * Compile: javac StudentRecordSystem.java
 * Run:     java StudentRecordSystem
 * Demo:    java StudentRecordSystem --demo
 */
public class StudentRecordSystem {

    static class Student {
        final int roll;
        final String name;
        final String branch;
        final double marks;

        Student(int roll, String name, String branch, double marks) {
            this.roll = roll;
            this.name = name;
            this.branch = branch;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return String.format("%-6d %-22s %-12s %.1f", roll, name, branch, marks);
        }
    }

    private final List<Student> students = new ArrayList<>();

    boolean add(Student s) {
        for (Student existing : students) {
            if (existing.roll == s.roll) {
                return false;
            }
        }
        students.add(s);
        return true;
    }

    Student search(int roll) {
        for (Student s : students) {
            if (s.roll == roll) {
                return s;
            }
        }
        return null;
    }

    boolean remove(int roll) {
        return students.removeIf(s -> s.roll == roll);
    }

    double averageMarks() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Student s : students) {
            total += s.marks;
        }
        return total / students.size();
    }

    void listAll() {
        if (students.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        System.out.printf("%-6s %-22s %-12s %s%n", "Roll", "Name", "Branch", "Marks");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.printf("Average marks: %.2f%n", averageMarks());
    }

    public static void main(String[] args) {
        StudentRecordSystem system = new StudentRecordSystem();
        if (args.length > 0 && args[0].equals("--demo")) {
            system.add(new Student(101, "Asha Rao", "AI & ML", 88.5));
            system.add(new Student(102, "Ravi Kumar", "AI & ML", 76.0));
            system.add(new Student(103, "Meena S", "CSE", 92.0));
            system.listAll();
            System.out.println("Search roll 102: " + system.search(102));
            return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1) Add  2) List  3) Search  4) Remove  5) Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    System.out.print("Roll: ");
                    int roll = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Branch: ");
                    String branch = sc.nextLine().trim();
                    System.out.print("Marks: ");
                    double marks = Double.parseDouble(sc.nextLine().trim());
                    System.out.println(system.add(new Student(roll, name, branch, marks))
                            ? "Added." : "Roll number already exists.");
                }
                case "2" -> system.listAll();
                case "3" -> {
                    System.out.print("Roll to search: ");
                    Student found = system.search(Integer.parseInt(sc.nextLine().trim()));
                    System.out.println(found == null ? "Not found." : found);
                }
                case "4" -> {
                    System.out.print("Roll to remove: ");
                    System.out.println(system.remove(Integer.parseInt(sc.nextLine().trim()))
                            ? "Removed." : "Not found.");
                }
                case "5" -> {
                    sc.close();
                    return;
                }
                default -> System.out.println("Enter a number from 1 to 5.");
            }
        }
    }
}
