package com.studentapp.main;

import java.util.Scanner;

import com.studentapp.dao.StudentDAO;
import com.studentapp.model.Student;
import com.studentapp.util.ValidationUtil;

/*
 * Console-based Student Management System
 * ---------------------------------------
 * Handles user input, validation, and menu flow.
 * All database logic is handled by StudentDAO.
 */
public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student (by ID)");
            System.out.println("4. Delete Student (by ID)");
            System.out.println("5. Search Student (by ID)");
            System.out.println("6. Count Number of Students");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                // ================= ADD STUDENT =================
                case 1: {

                    // NAME
                    String name;
                    while (true) {
                        System.out.print("Enter Name: ");
                        name = sc.nextLine().trim();
                        if (ValidationUtil.isValidName(name)) {
                            break;
                        } else {
                            System.out.println("Name must start with a letter and contain only characters");
                        }
                    }

                    // AGE
                    int age;
                    while (true) {
                        System.out.print("Enter Age: ");
                        age = sc.nextInt();
                        if (ValidationUtil.isValidAge(age)) {
                            break;
                        } else {
                            System.out.println("Age should be greater than zero");
                        }
                    }
                    sc.nextLine(); // clear buffer

                    // EMAIL
                    String email;
                    while (true) {
                        System.out.print("Enter Email: ");
                        email = sc.nextLine().trim();
                        if (ValidationUtil.isValidEmail(email)) {
                            break;
                        } else {
                            System.out.println("Email must contain '@' and end with '.com'");
                        }
                    }

                    // COURSE (simple input)
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    // MARKS
                    int marks;
                    while (true) {
                        System.out.print("Enter Marks: ");
                        marks = sc.nextInt();
                        if (ValidationUtil.isValidMarks(marks)) {
                            break;
                        } else {
                            System.out.println("Marks should be between 1 and 100");
                        }
                    }

                    Student s = new Student(name, age, email, course, marks);
                    dao.addStudent(s);
                    break;
                }

                // ================= VIEW STUDENTS =================
                case 2:
                    dao.viewStudents();
                    break;

                // ================= UPDATE STUDENT =================
                case 3: {
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("What do you want to update?");
                    System.out.println("1. Name  2. Email  3. Course  4. Marks  5. Age");
                    System.out.print("Enter choice: ");
                    int field = sc.nextInt();
                    sc.nextLine();

                    switch (field) {

                        case 1 -> { // UPDATE NAME
                            String newName;
                            while (true) {
                                System.out.print("Enter new name: ");
                                newName = sc.nextLine().trim();
                                if (ValidationUtil.isValidName(newName)) {
                                    break;
                                } else {
                                    System.err.println("Name must start with a letter and contain only characters");
                                }
                            }
                            dao.updateFieldById(id, "name", newName);
                        }

                        case 2 -> { // UPDATE EMAIL
                            String newEmail;
                            while (true) {
                                System.out.print("Enter new email: ");
                                newEmail = sc.nextLine().trim();
                                if (ValidationUtil.isValidEmail(newEmail)) {
                                    break;
                                } else {
                                    System.err.println("Email must contain '@' and end with '.com'");
                                }
                            }
                            dao.updateFieldById(id, "email", newEmail);
                        }

                        case 3 -> { // UPDATE COURSE
                            System.out.print("Enter new course: ");
                            String newCourse = sc.nextLine();
                            dao.updateFieldById(id, "course", newCourse);
                        }

                        case 4 -> { // UPDATE MARKS
                            int newMarks;
                            while (true) {
                                System.out.print("Enter new marks: ");
                                newMarks = sc.nextInt();
                                if (ValidationUtil.isValidMarks(newMarks)) {
                                    break;
                                } else {
                                    System.err.println("Marks should be between 1 and 100");
                                }
                            }
                            dao.updateFieldById(id, "marks", newMarks);
                        }

                        case 5 -> { // UPDATE AGE
                            int newAge;
                            while (true) {
                                System.out.print("Enter new age: ");
                                newAge = sc.nextInt();
                                if (ValidationUtil.isValidAge(newAge)) {
                                    break;
                                } else {
                                    System.err.println("Age should be greater than zero");
                                }
                            }
                            dao.updateFieldById(id, "age", newAge);
                        }

                        default -> System.out.println("Invalid update choice");
                    }
                    break;
                }

                // ================= DELETE =================
                case 4: {
                    System.out.print("Enter student ID to delete: ");
                    int delId = sc.nextInt();
                    sc.nextLine();

                    // 🔴 CONFIRMATION HERE
                    System.out.print("Are you sure you want to delete this student? (Yes/No): ");
                    char confirm = sc.nextLine().trim().toUpperCase().charAt(0);

                    if (confirm == 'Y') {
                        dao.deleteStudentById(delId);
                    } else {
                        System.out.println("Delete operation cancelled");
                    }
                    break;
                }


                // ================= SEARCH =================
                case 5:
                    System.out.print("Enter student ID to search: ");
                    dao.searchStudentById(sc.nextInt());
                    break;

                // ================= COUNT =================
                case 6:
                    int total = dao.countStudents();
                    System.out.println("Total No. of Students: " + total);
                    break;

                // ================= EXIT =================
                case 7:
                    System.out.println("Exiting application...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
