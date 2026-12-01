/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nuhaa
 */
public class Person {
    private String id;
    private String name;
    private String email;
    
    public Person(String id, String name, String email){
        this.id=id;
        this.name=name;
        this.email=email;
        
        
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getDetails(){
        return "ID: "+id+ " ,Name: "+name+ ",Email: "+email;
                
    }
}
