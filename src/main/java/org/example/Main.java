package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                String[] students = new String[5];
                int[][] grades = new int[5][3];

                // Step 1: Enter students data
                for (int i = 0; i < 5; i++) {

                    System.out.println("Enter name for student: " + (i + 1));
                    students[i] = scanner.nextLine();

                    for (int j = 0; j < 3; j++) {

                        System.out.println("Subject: " + (j + 1));
                        int grade = scanner.nextInt();

                        while (grade < 0 || grade > 100) {
                            System.out.println("Invalid grade! Enter a value between 0 and 100:");
                            grade = scanner.nextInt();
                        }

                        grades[i][j] = grade;
                    }

                    scanner.nextLine();
                }


                while (true) {

                    System.out.println("===== Student Grade Management =====");
                    System.out.println("1. Display All Students Names");
                    System.out.println("2. Display All Students Grades");
                    System.out.println("3. Search Student by Name");
                    System.out.println("4. Count Passed Students");
                    System.out.println("5. Exit");
                    System.out.println("Enter your choice: ");

                    int choice = scanner.nextInt();

                    switch (choice) {

                        case 1:
                            for (int i = 0; i < students.length; i++) {
                                System.out.println(students[i]);
                            }
                            break;

                        case 2:
                            for (int i = 0; i < students.length; i++) {

                                System.out.println("Student: " + students[i]);

                                for (int j = 0; j < grades[i].length; j++) {
                                    System.out.println("Subject " + (j + 1) + ": " + grades[i][j]);
                                }
                            }
                            break;

                        case 3:
                            scanner.nextLine();
                            searchName(scanner, students, grades);
                            break;

                        case 4:
                            countPassedStudents(grades);
                            break;

                        case 5:
                            System.out.println("THANK YOU!");
                            scanner.close();
                            return;

                        default:
                            System.out.println("Invalid choice!");
                    }
                }
            }

            public static void searchName(Scanner scanner, String[] students, int[][] grades) {

                System.out.println("Enter student name to search:");
                String searchName = scanner.nextLine();

                boolean found = false;

                for (int i = 0; i < students.length; i++) {

                    if (students[i].equalsIgnoreCase(searchName)) {

                        System.out.println("Student Found: " + students[i]);

                        for (int j = 0; j < 3; j++) {
                            System.out.println("Subject " + (j + 1) + ": " + grades[i][j]);
                        }

                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student not found!");
                }

            }

            public static void countPassedStudents(int[][] grades) {

                int count = 0;

                for (int i = 0; i < grades.length; i++) {

                    boolean passed = true;

                    for (int j = 0; j < grades[i].length; j++) {

                        if (grades[i][j] < 50) {
                            passed = false;
                            break;
                        }
                    }

                    if (passed) {
                        count++;
                    }
                }

                System.out.println("Passed students is: " + count);


            }
        }

