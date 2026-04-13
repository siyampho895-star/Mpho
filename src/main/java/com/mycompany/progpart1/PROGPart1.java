package com.mycompany.progpart1;

import java.util.Scanner;


public class PROGPart1 {

    public static void main(String[] args) {
        //Scanner input:
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter first name:");
        String name= input.nextLine();
        
        System.out.println("Enter last name:");
        String surname = input.nextLine();
        
        System.out.println("Create password");
        String password = input.nextLine();
        
        System.out.println("Create username");
        String username = input.nextLine();
        
        System.out.println("Enter cellphone number, with +27:");
        String cellphonenumber = input.nextLine();
                Login user = new Login (name,surname,username,password,cellphonenumber);
                       
        


        
        //Login
        System.out.println("\nLOGIN");
        
        System.out.println("Enter username:");
        String loginUser = input.nextLine();
        
        System.out.println("Enter password");
        String loginPass = input.nextLine();
        
       boolean loginStatus = user.loginUser(loginUser, loginPass);
       
       System.out.println(user.returnLoginStatus(loginStatus, name, surname));
    }
}
                
                
        
        
        
    

