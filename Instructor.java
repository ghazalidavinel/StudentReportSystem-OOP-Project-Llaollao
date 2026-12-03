/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nuhaa
 */
/**
 * Instructor is a subclass of Person (inheritance).
 * It inherits id, name and email from Person and adds a department.
 * Member 2: Data Models Lead
 */
public class Instructor extends Person {
    // Extra attribute that only an Instructor has
    private String department;

    // Constructor: passes id, name and email up to the Person constructor,
    // then sets the department
    public Instructor(String id, String name, String email, String department){
        super(id, name, email);  // calls the Person constructor
        this.department = department;
    }

    // Getter: returns the instructor's department
    public String getDepartment(){
        return department;
    }

    // Setter: updates the instructor's department
    public void setDepartment(String department){
        this.department = department;
    }

    // Overrides Person.getDetails() (polymorphism): reuses the parent's text
    // with super.getDetails() and adds the department at the end
    @Override
    public String getDetails(){
        return super.getDetails() + ", Department: " + department;
    }
}

