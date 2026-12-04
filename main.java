import grades.*;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    public static void displayMenu() {
        System.out.println("===== Student Grade Manager =====");
        System.out.println("1 - Display all");
        System.out.println("2 - Search by ID");
        System.out.println("3 - Update grades");
        System.out.println("4 - Highest average");
        System.out.println("5 - Display passed students");
        System.out.println("6 - Pass/fail totals");
        System.out.println("7 - Display students sorted by average");
        System.out.println("0 - Exit");
    }

    public static void displayAll(Student[] students) {
        System.out.println("Number of Registered Students: " + Student.getStudentCount());

        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    public static void searchStudent(Student[] students) {
        System.out.println("Enter Student ID to Search:");
        int id = input.nextInt();
        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                students[i].displayInfo();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }
    public static void updateGrades(Student[] students) {
        System.out.println("Enter Student ID:");
        int id = input.nextInt();
        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                System.out.println("Enter New Math Grade:");
                double math = input.nextDouble();
                while (math < 0 || math > 100) {
                    System.out.println("Invalid Grade. Enter Again:");
                    math = input.nextDouble();
                }
                System.out.println("Enter New Science Grade:");
                double science = input.nextDouble();
                while (science < 0 || science > 100) {
                    System.out.println("Invalid Grade. Enter Again:");
                    science = input.nextDouble();
                }
                students[i].setMathGrade(math);
                students[i].setScienceGrade(science);
                System.out.println("Grades Updated Successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }
    public static void highestAverage(Student[] students) {
        Student highest = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > highest.getAverage()) {
                highest = students[i];
            }
        }
        System.out.println("Student with Highest Average:");
        highest.displayInfo();
    }
    public static void displayPassed(Student[] students) {
        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() >= 60) {
                students[i].displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students passed.");
        }
    }
    public static void displayPassFailTotals(Student[] students) {
        int passed = 0;
        int failed = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }
        System.out.println("Passed Students: " + passed);
        System.out.println("Failed Students: " + failed);
    }
    public static void sortStudents(Student[] students) {
    for (int i = 0; i < students.length - 1; i++) {
        for (int j = 0; j < students.length - 1 - i; j++) {
            if (students[j].getAverage() < students[j + 1].getAverage()) {
                Student temp = students[j];
                students[j] = students[j + 1];
                students[j + 1] = temp;
            }
        }
    }
    System.out.println("Students Sorted From Highest To Lowest Average:");

    for (int i = 0; i < students.length; i++) {
        students[i].displayInfo();
    }
}
    public static void main(String[] args) {
        System.out.println("Enter The Number Of Students:");
        int n = input.nextInt();
        while (n <= 0) {
            System.out.println("Invalid Number, Enter Again:");
            n = input.nextInt();
        }
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("===== Enter Data For Student " + (i + 1) + " =====\n");
            System.out.println("Enter Student ID:");
            int id = input.nextInt();
            boolean found;
            do {
                found = false;
                for (int j = 0; j < i; j++) {
                    if (students[j].getId() == id) {
                        found = true;
                        break;
                    }
                }
                if (found) {
                    System.out.println("ID already exists. Enter another ID:");
                    id = input.nextInt();
                }
            } while (found);
            System.out.println("Enter Student Name:");
            input.nextLine();
            String name = input.nextLine();
            System.out.println("Enter Math Grade:");
            double math = input.nextDouble();
            while (math < 0 || math > 100) {
                System.out.println("Invalid grade. Enter Math Grade again:");
                math = input.nextDouble();
            }
            System.out.println("Enter Science Grade:");
            double science = input.nextDouble();
            while (science < 0 || science > 100) {
                System.out.println("Invalid grade. Enter Science Grade again:");
                science = input.nextDouble();
            }
            students[i] = new Student(id, name, math, science);
            System.out.println("Student " + (i + 1) + " Added Successfully!");
        }
        int choice;
        do {
            displayMenu();
            System.out.println("Enter Your Choice:");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    displayAll(students);
                    break;
                case 2:
                    searchStudent(students);
                    break;
                case 3:
                    updateGrades(students);
                    break;
                case 4:
                    highestAverage(students);
                    break;
                case 5:
                    displayPassed(students);
                    break;
                case 6:
                    displayPassFailTotals(students);
                    break;
                case 7:
                    sortStudents(students);
                    break;    
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 0);
    }
}
