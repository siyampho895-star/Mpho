
package com.mycompany.progpart1;

public class Login {

private String firstname;
private String lastname;
private String username;
private String password;
private String cellphonenumber;

public Login(String username, String password, String cellphonenumber, String password1, String cellphonenumber1) {
    this.username = username;
    this.password = password;
    this.cellphonenumber = cellphonenumber;
    
}

//Username must contain an underscore (_) and be <= 5 character:
public boolean checkUserName(String username) {
    return username.contains("_") && username.length() <= 5;
}
    
//Password rules:
public boolean checkPasswordComplexity() {
    
    boolean length = password.length() >= 8;
    boolean capital = password.matches(".*[A-Z].*");
    boolean number = password.matches(".*[0-9].*");
    boolean special = password.matches(".*[^a-zA-Z0-9].*");
    
    return length && capital && number && special;
}

//SA international format +27 and 9 more digits:
public boolean checkCellPhoneNumber() {
    return cellphonenumber.matches("^\\+27[0-9]{9}$");
}

//Registration message:
public String registerUser() {
    
    if (!checkUserName(username)) {
        return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in.";
    }
    
    if (!checkPasswordComplexity())
    {
        
return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
    }
    
    if (!checkCellPhoneNumber()) {
        return "Cell phone number incorrectly formatted or does not contain international code.";
    }
    
    return "User registered successfully.";
}

//Login verification:
public boolean loginUser(String enteredUsername, String enteredPassword)
{
    return
 enteredUsername.equals(username) &&
 enteredPassword .equals(password); 
}

//Login message must display:
public String
returnLoginStatus(boolean status, String firstName, String lastName) {
    
    if(status) {
        return "Welcome "+
   firstname + "," + lastname 
                + " is great to see you again.";
    }else{
        return "Username or password, please try again.";
    }
}
}
                
    
                
                
                
    
    