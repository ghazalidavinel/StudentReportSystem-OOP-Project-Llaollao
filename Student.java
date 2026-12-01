/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nuhaa
 */
public class Student extends Person{
    private String program;
    private double gpa;
    private double attendance;
    public Student (String id, String name, String email, String program, double gpa, double attendance){
        super(id, name, email);
        this.program=program;
        this.gpa=gpa;
        this.attendance=attendance;
        
    }
    public String getProgram(){
        return program;
    }
    public double getGpa(){
        return gpa;
    }
    public double getAttendance(){
        return attendance;
    }
    public void setProgram (String program){
        this.program=program;
    }
    public void setGpa(double gpa){
        this.gpa=gpa;
    }
    public void setAttendance(double attendance){
        this.attendance=attendance;
    }
    @Override
    public String getDetails(){
        return super.getDetails() + ",Program:"+program+", GPA:"+gpa+", Attendance:" +attendance+"%" ;
        
    }
}
