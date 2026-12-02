import java.util.ArrayList;


public class AuthManager {
  private ArrayList<User> userList;
  private User currentUser;

  public AuthManager(){
    userList = new ArrayList<User>();
    currentUser = null;
  }

  public boolean signUp(String userID, String username, String password, String role){
    for (int i = 0; i < userList.size(); i++){
        User u = userList.get(i);
     if (u.getUsername().equals(username)){
        return false;
     }
    }

    User newUser = new User(userID, username, password, role);
    userList.add(newUser);
    return true;
  }

  public User login(String username, String password){
    for(int i = 0; i < userList.size(); i++){
        User u= userList.get(i);
        if(u.getUsername().equals(username) && u.getPassword().equals(password)){
            currentUser = u;
            return u;
        }
    }
    return null;
  }
  public void logout(){
    currentUser = null;
  }

  public boolean isLoggedIn(){
    return currentUser != null;
  }

  public User getCurrentUser(){
    return currentUser;
  }
  
  public ArrayList<User> getUserList(){
    return userList;
  }

  public void setUserList(ArrayList<User> users){
    userList = users;
  }
}
