# StudentReportSystem

## Project Goals
StudentReportSystem is a Java console-based (CLI) application for managing student records and generating performance reports. It is developed as an Object-Oriented Programming (OOP) group project with the following goals:

- Apply OOP concepts such as inheritance, method overriding, and encapsulation
- Manage student records dynamically using `ArrayList`
- Analyze student performance (GPA, attendance, pass/fail, ranking)
- Save and load data persistently using text file handling
- Practice team collaboration using GitHub (branching, pull requests, code review, and issue tracking)

## Team Members

| No. | Name | Matric No. | Assigned Classes | Responsibility |
|---|---|---|---|---|
| 1 | Nurin Izzati Binti Nor Shahfizan | 2510624 | `User.java`, `AuthManager.java` | User entity, login, sign-up, and session verification |
| 2 | Nurun Nuha Binti Abdullah | 2510480 | `Person.java`, `Student.java`, `Instructor.java` | Person superclass, Student and Instructor subclasses, inheritance and method overriding |
| 3 | Nurdhaniyah Soffia Binti Mohd Azri | 2510524 | `StudentManager.java` | ArrayList storage, add, search (ID/name), edit, and delete student records |
| 4 | Ghazali Davin El | 2514419 | `GradeAnalytics.java`, `PerformanceReport.java` | Class average GPA, attendance percentage, pass/fail filter, and top student ranking |
| 5 | Ibrahim MD | 2515313 | `FileManager.java`, `MainApp.java` | Save/load data to text file, CLI menu loop, and integration of all classes |

## Features
- **Authentication:** user login, sign-up, and session verification
- **Data Models:** `Person` superclass with `Student` and `Instructor` subclasses (inheritance and method overriding)
- **Student Management:** add, search (by ID or name), edit, and delete student records
- **Analytics:** calculate class average GPA and attendance percentage
- **Performance Report:** filter pass/fail students and rank top-performing students
- **File Handling:** save and load student data to and from a text file (`.txt`)
- **CLI Menu:** interactive main menu loop integrating all features

## Project Structure
```
StudentReportSystem/
├── User.java
├── AuthManager.java
├── Person.java
├── Student.java
├── Instructor.java
├── StudentManager.java
├── GradeAnalytics.java
├── PerformanceReport.java
├── FileManager.java
└── MainApp.java
```

## How to Run

### Requirements
- **JDK** (version 11 or above)
- **NetBeans IDE**

### Steps (Download ZIP)
1. On GitHub, select the `main` branch, click the green **Code** button, then click **Download ZIP**.
2. Extract the ZIP file.
3. In NetBeans, go to **File > New Project > Java with Ant > Java Application**, enter the project name `StudentReportSystem`, uncheck **Create Main Class**, then click **Finish**.
4. Copy all `.java` files from the extracted folder into the project's `src` folder.
5. Right-click the project and select **Clean and Build**.
6. Right-click `MainApp.java` and select **Run File** (Shift+F6). The menu appears in the **Output** window.

## GitHub Workflow
- `main`: final version of the code (all changes reviewed and approved)
- Each member works on their own branch:

| Member | Branch |
|---|---|
| Nurin Izzati | `user-authmanager` |
| Nurun Nuha | `person-student-instructor` |
| Nurdhaniyah Soffia | `studentmanager` |
| Ghazali Davin El | `gradeanalytics-performancereport` |
| Ibrahim MD | `filemanager-mainapp` |

- Changes are merged into `main` through **Pull Requests** with code review by another team member
- Tasks and bugs are tracked using **GitHub Issues**
- Merge order: `person-student-instructor` first, `filemanager-mainapp` last (it integrates all classes)
