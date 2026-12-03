/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nuhaa
 */
// 
/**
 * Person is the superclass (parent class) for Student and Instructor.
 * It stores the details that every person in the system shares.
 * Member 2: Data Models Lead
 */
public class Person {
    // Attributes are private (encapsulation), so they can only be
    // accessed through the getters and setters below
    private String id;     // unique ID used to search, edit and delete
    private String name;
    private String email;

    // Constructor: sets the starting values when a Person object is created
    public Person(String id, String name, String email){
        this.id = id;        // "this" refers to the attribute, not the parameter
        this.name = name;
        this.email = email;
    }

    // Getters: return the value of each attribute
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }

    // Setters: allow the name and email to be updated later.
    // There is no setId() because an ID should not change once it is created.
    public void setName(String name){
        this.name = name;
    }
    public void setEmail(String email){
        this.email = email;
    }

    // Returns the person's details as one line of text.
    // Student and Instructor override this method to add their own fields.
    public String getDetails(){
        return "ID: " + id + ", Name: " + name + ", Email: " + email;
    }
}
