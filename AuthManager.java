//Import & Fields
//using 'import java.util.ArrayList;' because we use Arraylist to store list of User Object that can increased or decreased.

import java.util.ArrayList;

// store 'userList' because the program hold the registered user account when the system is running.
// store 'currentUser' because we want the system to remember who is the user that using the system at the moment.
// if no user is using then it return null.
public class AuthManager {
  private ArrayList<User> userList;
  private User currentUser;

  //Constructor
  //create an empty 'userList' by using (userList = new ArrayList<User>();)
  // (currentUser = null;) is used to state that no one is logging in.
  public AuthManager(){
    userList = new ArrayList<User>();
    currentUser = null;
  }

  //Method signUp()
  //Register a new user if username is not taken
  public boolean signUp(String userId, String username, String password, String role){
     // for loop is used before userList.add() to makesureif the username that want to be registered already exist or not.
    for (int i = 0; i < userList.size(); i++){
        User u = userList.get(i);
        //check null safely before comparing names
     if (u != null && u.getUsername() != null && u.getUsername().equals(username)){
        return false; // username already exist so it return false meaning the sign up fails.
     }
    }

    //Creates new user object
    // after successfull registration, add it to the list
    // and back to the homepage successfully
    User newUser = new User(userId, username, password, role);
    userList.add(newUser);
    return true;
  }

  //Method Login
  //check the username and password against all user
  // if user matched, proceed login
  //if not return false meaning fail.
  public boolean login(String username, String password){
    // loop through every user in the userList to find matching account
    for(int i = 0; i < userList.size(); i++){
        User u= userList.get(i);
        // Both username and password must match using && and .equals()
        if (u != null
          && u.getUsername() != null
          && u.getPassword() != null
          && u.getUsername().equals(username)
          && u.getPassword().equals(password)){
            currentUser = u; // save user as the active logged-in user
            return true; // login success and return true
        }
    }

    // it will return if the system checked and found no match data
    // meaning the login failed
    return false; 
  }

  //Session & List Helper Method (logout, isLoggedIn, getCurrentUser, getUserList, setUserList)
  // Logs out of the current use by clearing the active session
  public void logout(){
    currentUser = null;
  }

  // return true if a user id currently logged in,
  public boolean isLoggedIn(){
    // or false if currentUser is null.
    return currentUser != null;
  }

  // return currently logged in user
  public User getCurrentUser(){
    // null if nobody is logged in
    return currentUser;
  }
  
  //Return full list of users so the others classes can access
  public ArrayList<User> getUserList(){
    return userList;
  }

  //replace userList with a given list of users (from txt. file)
  public void setUserList(ArrayList<User> users){
    if (users != null){
      userList = users;
    } else {
      userList = new ArrayList<User>();
    }
    
  }
}
