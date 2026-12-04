package com.mycompany.mainapp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * FileManager: saves and loads Student and User data using .txt files.
 * Each record is one line, and the values are separated by the '|' symbol.
 *   students.txt -> id|name|email|program|gpa|attendance
 *   users.txt    -> userId|username|password|role
 */
public class FileManager {

    // '|' separates the values on each line. SPLIT_REGEX is the same symbol
    // written in the way Java's split() needs it.
    private static final String SEPARATOR = "|";
    private static final String SPLIT_REGEX = "\\|";

    private final String studentFile;
    private final String userFile;

    // Default constructor: uses the normal file names.
    public FileManager() {
        this("students.txt", "users.txt");
    }

    // Constructor that allows custom file names.
    public FileManager(String studentFile, String userFile) {
        this.studentFile = studentFile;
        this.userFile = userFile;
    }

    // ---------- Getters ----------
    public String getStudentFile() {
        return studentFile;
    }

    public String getUserFile() {
        return userFile;
    }

    // ---------- STUDENTS ----------

    /** Writes every student in the list into students.txt (one student per line). */
    public boolean saveStudents(ArrayList<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(studentFile))) {
            for (Student s : students) {
                writer.write(clean(s.getId()) + SEPARATOR
                        + clean(s.getName()) + SEPARATOR
                        + clean(s.getEmail()) + SEPARATOR
                        + clean(s.getProgram()) + SEPARATOR
                        + s.getGpa() + SEPARATOR
                        + s.getAttendance());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
            return false;
        }
    }

    /** Reads students.txt and returns the students as an ArrayList. */
    public ArrayList<Student> loadStudents() {
        ArrayList<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(studentFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(SPLIT_REGEX, -1);
                if (p.length < 6) {
                    System.out.println("Skipped malformed student line: " + line);
                    continue;
                }
                try {
                    double gpa = Double.parseDouble(p[4]);
                    double attendance = Double.parseDouble(p[5]);
                    // Student(id, name, email, program, gpa, attendance)
                    students.add(new Student(p[0], p[1], p[2], p[3], gpa, attendance));
                } catch (NumberFormatException e) {
                    System.out.println("Skipped student line with invalid number: " + line);
                }
            }
        } catch (IOException e) {
            // File not found on first run is normal - start with an empty list.
            System.out.println("No student file found (" + studentFile + "). Starting empty.");
        }
        return students;
    }

    // ---------- USERS ----------

    /** Writes every user into users.txt (one user per line, 4 values). */
    public boolean saveUsers(ArrayList<User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(userFile))) {
            for (User u : users) {
                // FIX 1: now saves all 4 values, including userId.
                writer.write(clean(u.getUserId()) + SEPARATOR
                        + clean(u.getUsername()) + SEPARATOR
                        + clean(u.getPassword()) + SEPARATOR
                        + clean(u.getRole()));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
            return false;
        }
    }

    /** Reads users.txt and returns the users as an ArrayList. */
    public ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(userFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(SPLIT_REGEX, -1);
                // FIX 2: each line must have 4 values now (was 3).
                if (p.length < 4) {
                    System.out.println("Skipped malformed user line: " + line);
                    continue;
                }
                // FIX 3: User needs 4 values: User(userId, username, password, role).
                users.add(new User(p[0], p[1], p[2], p[3]));
            }
        } catch (IOException e) {
            // File not found on first run is normal - start with an empty list.
            System.out.println("No user file found (" + userFile + "). Starting empty.");
        }
        return users;
    }

    // ---------- HELPER ----------

    /** Stops a '|' typed by the user from breaking the file format. */
    private String clean(String text) {
        return text == null ? "" : text.replace(SEPARATOR, "/");
    }
}
