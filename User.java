// 1. Class Declaration and Private Fields
// public class is used to allow the other classes to access and create object 'User'
public class User{
    private String userId;
    private String username;
    private String password;
    private String role;
    // private is used to protect sensitive data (personal information) 
    // so that the outside classes cannot easily gain access 
    // if outside classes want to gain access, they need to use (GET/SET)

    //Default Constructor (User())
    //allows to create an empty User object before setting fields via 'setters' or 'file loading'
    public User(){

    }

    //Parameterized Constructor = take input values inside brackets () to create User object with data right away
    //'this.' is used to avoid name confusion
    //it is because the name of the parameters is the same as the attributes.
    public User(String userId, String username, String password, String role){
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters & Setters
    // 'get..' is used to when the outside classes want to access the private attributes
    // so the other classes have to 'call' using 'get..'
        public String getUserId() {
           return userId;
    }

    //'set..' is used to allow value changes using method public
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    //Method toString()
    // '@Override' replaces java default 'toString()' so printing a User shows readable text instead of memory code
    //'password' is excluded to keep sensitive data safe
    @Override 
    public String toString(){
        return "User ID: " + userId + ", Username: " + username + ", Role: " + role;
    }
    
}