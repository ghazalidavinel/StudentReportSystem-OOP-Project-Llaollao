package com.mycompany.mainapp;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * MainApp: the main class of the Student Record System (console version).
 * It does not do the work itself. It shows menus and calls the other classes:
 *   AuthManager      -> sign up / login / logout
 *   StudentManager   -> add, search, update, remove students
 *   GradeAnalytics   -> calculations (averages, pass/fail, top students)
 *   PerformanceReport-> turns the calculations into printable text
 *   FileManager      -> saves and loads data from .txt files
 */
public class MainApp {

    // One shared Scanner to read what the user types on the keyboard.
    private static final Scanner input = new Scanner(System.in);

    // The "workers" of the program (one object each).
    private static final AuthManager authManager = new AuthManager();
    private static final StudentManager studentManager = new StudentManager();
    private static final FileManager fileManager = new FileManager();

    // Pass rule: GPA must be at least 2.00 AND attendance at least 80%.
    private static final GradeAnalytics analytics = new GradeAnalytics(2.0, 80.0);
    private static final PerformanceReport report = new PerformanceReport(analytics);

    // ===================== PROGRAM STARTS HERE =====================
    public static void main(String[] args) {
        loadAllData();      // 1. bring saved data back into the ArrayLists
        authMenu();         // 2. login / sign up screen (main menu opens after login)
        saveAllData();      // 3. save everything before the program closes
        System.out.println("Goodbye! Data has been saved.");
    }

    // ===================== LOAD AND SAVE =====================

    /** Reads users.txt and students.txt and puts the data into the ArrayLists. */
    private static void loadAllData() {
        // Users: AuthManager has setUserList(), so we give the whole list at once.
        authManager.setUserList(fileManager.loadUsers());

        // Students: StudentManager has no setter, so we add them one by one.
        // addStudent() also skips duplicate IDs automatically.
        ArrayList<Student> loaded = fileManager.loadStudents();
        for (Student s : loaded) {
            studentManager.addStudent(s);
        }
        System.out.println("Loaded " + authManager.getUserList().size() + " user(s) and "
                + studentManager.getStudentCount() + " student(s).");
    }

    /** Writes the current ArrayLists into users.txt and students.txt. */
    private static void saveAllData() {
        boolean usersOk = fileManager.saveUsers(authManager.getUserList());
        boolean studentsOk = fileManager.saveStudents(studentManager.getAllStudents());
        if (usersOk && studentsOk) {
            System.out.println("Data saved successfully.");
        } else {
            System.out.println("Warning: some data could not be saved.");
        }
    }

    // ===================== LOGIN SCREEN =====================

    /** First menu: login, sign up, or exit. Repeats until the user chooses Exit. */
    private static void authMenu() {
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("===== STUDENT RECORD SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Sign up");
            System.out.println("3. Exit");
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    handleLogin();
                    break;
                case 2:
                    handleSignUp();
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 3.");
            }
        }
    }

    /** Asks for username and password. If correct, opens the main menu. */
    private static void handleLogin() {
        String username = readText("Username: ");
        String password = readText("Password: ");

        if (authManager.login(username, password)) {
            System.out.println("Login successful. Welcome, " + authManager.getCurrentUser().getUsername()
                    + " (" + authManager.getCurrentUser().getRole() + ")!");
            mainMenu();   // the user stays inside here until they logout
        } else {
            System.out.println("Login failed. Wrong username or password.");
        }
    }

    /** Creates a new account and saves it to users.txt right away. */
    private static void handleSignUp() {
        String username = readText("Choose a username: ");
        String password = readText("Choose a password: ");

        System.out.println("Role: 1. Admin  2. Instructor");
        int roleChoice = readInt("Choose role: ");
        String role = (roleChoice == 1) ? "Admin" : "Instructor";

        // The user ID is made automatically: U001, U002, U003, ...
        String userId = String.format("U%03d", authManager.getUserList().size() + 1);

        if (authManager.signUp(userId, username, password, role)) {
            System.out.println("Sign up successful! You can login now.");
            fileManager.saveUsers(authManager.getUserList());   // save the new account
        } else {
            System.out.println("Sign up failed. That username is already taken.");
        }
    }

    // ===================== MAIN MENU (after login) =====================

    /** The main menu. Repeats until the user logs out. */
    private static void mainMenu() {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println();
            System.out.println("===== MAIN MENU =====");
            System.out.println("1.  Add student");
            System.out.println("2.  View all students");
            System.out.println("3.  Search student by ID");
            System.out.println("4.  Search student by name");
            System.out.println("5.  Update student");
            System.out.println("6.  Remove student");
            System.out.println("7.  Class summary report");
            System.out.println("8.  Top students report");
            System.out.println("9.  Pass / fail report");
            System.out.println("10. Individual student report");
            System.out.println("11. Save data");
            System.out.println("12. Logout");
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:  addStudent();          break;
                case 2:  viewAllStudents();     break;
                case 3:  searchById();          break;
                case 4:  searchByName();        break;
                case 5:  updateStudent();       break;
                case 6:  removeStudent();       break;
                case 7:  System.out.println(report.summaryReport(studentManager.getAllStudents())); break;
                case 8:  topStudents();         break;
                case 9:  System.out.println(report.passFailReport(studentManager.getAllStudents())); break;
                case 10: individualReport();    break;
                case 11: saveAllData();         break;
                case 12:
                    saveAllData();               // auto-save before leaving
                    authManager.logout();
                    System.out.println("You have been logged out.");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 12.");
            }
        }
    }

    // ===================== MENU ACTIONS =====================

    private static void addStudent() {
        System.out.println("--- Add Student ---");
        String id = readText("Student ID: ");
        if (studentManager.getStudentById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        String name = readText("Name: ");
        String email = readText("Email: ");
        String program = readText("Program: ");
        double gpa = readDouble("GPA (0.00 - 4.00): ", 0.0, 4.0);
        double attendance = readDouble("Attendance % (0 - 100): ", 0.0, 100.0);

        Student student = new Student(id, name, email, program, gpa, attendance);
        if (studentManager.addStudent(student)) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Could not add student.");
        }
    }

    private static void viewAllStudents() {
        ArrayList<Student> all = studentManager.getAllStudents();
        System.out.println("--- All Students (" + studentManager.getStudentCount() + ") ---");
        if (all.isEmpty()) {
            System.out.println("No student records yet.");
            return;
        }
        for (Student s : all) {
            System.out.println(s.getDetails());
        }
    }

    private static void searchById() {
        String id = readText("Enter student ID: ");
        Student found = studentManager.getStudentById(id);
        if (found == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(found.getDetails());
        }
    }

    private static void searchByName() {
        String name = readText("Enter name (or part of a name): ");
        ArrayList<Student> matches = studentManager.searchByName(name);
        if (matches.isEmpty()) {
            System.out.println("No student found.");
            return;
        }
        System.out.println(matches.size() + " student(s) found:");
        for (Student s : matches) {
            System.out.println(s.getDetails());
        }
    }

    /** Updates a student. Pressing Enter on a question keeps the old value. */
    private static void updateStudent() {
        String id = readText("Enter ID of the student to update: ");
        Student existing = studentManager.getStudentById(id);
        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Current record: " + existing.getDetails());
        System.out.println("(Press Enter to keep the current value)");

        String name = readOptionalText("New name [" + existing.getName() + "]: ", existing.getName());
        String email = readOptionalText("New email [" + existing.getEmail() + "]: ", existing.getEmail());
        String program = readOptionalText("New program [" + existing.getProgram() + "]: ", existing.getProgram());
        double gpa = readOptionalDouble("New GPA [" + existing.getGpa() + "]: ", existing.getGpa(), 0.0, 4.0);
        double attendance = readOptionalDouble("New attendance [" + existing.getAttendance() + "]: ",
                existing.getAttendance(), 0.0, 100.0);

        if (studentManager.updateStudent(existing.getId(), name, email, program, gpa, attendance)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Update failed.");
        }
    }

    private static void removeStudent() {
        String id = readText("Enter ID of the student to remove: ");
        Student existing = studentManager.getStudentById(id);
        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("About to remove: " + existing.getDetails());
        String sure = readText("Are you sure? (y/n): ");
        if (sure.equalsIgnoreCase("y")) {
            studentManager.removeStudent(id);
            System.out.println("Student removed.");
        } else {
            System.out.println("Cancelled. Nothing was removed.");
        }
    }

    private static void topStudents() {
        int n = readInt("How many top students to show? ");
        // topStudents() sorts by GPA and the report prints the ranked list.
        ArrayList<Student> top = analytics.topStudents(studentManager.getAllStudents(), n);
        System.out.println(report.topStudentsReport(top));
    }

    private static void individualReport() {
        String id = readText("Enter student ID: ");
        Student student = studentManager.getStudentById(id);   // null if not found
        System.out.println(report.studentReport(student));
    }

    // ===================== INPUT HELPERS =====================
    // These make sure the program does not crash if the user types
    // letters instead of numbers, or leaves an answer empty.

    /** Asks until the user types a whole number. */
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    /** Asks until the user types a number between min and max. */
    private static double readDouble(String message, double min, double max) {
        while (true) {
            System.out.print(message);
            String line = input.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Number must be between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    /** Asks until the user types something that is not empty. */
    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String line = input.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This cannot be empty.");
        }
    }

    /** Like readText, but an empty answer keeps the old value. */
    private static String readOptionalText(String message, String oldValue) {
        System.out.print(message);
        String line = input.nextLine().trim();
        return line.isEmpty() ? oldValue : line;
    }

    /** Like readDouble, but an empty answer keeps the old value. */
    private static double readOptionalDouble(String message, double oldValue, double min, double max) {
        while (true) {
            System.out.print(message);
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                return oldValue;
            }
            try {
                double value = Double.parseDouble(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Number must be between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
