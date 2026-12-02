public class User{
    private String userID;
    private String username;
    private String password;
    private String role;
    // The purpose of using "private" is because we want to make sure the data stored inside 'USER' cannot be changed

    public User(){

    }

    public User(String userID, String username, String password, String role){
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.role = role;
        // The purpose of 'this' refer to the attribute that is owned by an object so that it wont get confused if there is another parameter that use the same name
    }

        public String getUserID() {
           return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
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

    @Override 
    public String toString(){
        return "User ID: " + userID + ", Username: " + username + ", Role: " + role;
    }
    
}