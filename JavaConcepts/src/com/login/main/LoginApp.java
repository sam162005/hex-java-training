package com.login.main;
import com.login.enums.Role;
import com.login.service.AuthService;

import java.util.*;

public class LoginApp {
    void main(){
        Scanner sc=new Scanner(System.in);
        AuthService authService=new AuthService();
        while(true){
            IO.println("1.Login");
            IO.println("2.SignUp as Learner");
            IO.println("3.Reset password");
            IO.println("4.Exit");
            int input = sc.nextInt();
            if(input==0){
                IO.println("EXITING...");
                break;
            }
            switch(input){
                case 1 -> {
                    IO.println("Enter Username:");
                    String username = sc.next();
                    IO.println("Enter Password:");
                    String password = sc.next();
                    boolean isValid = authService.processLogin(username,password);
                    if(isValid){
                        IO.println("Welcome " + username);
                        break;
                    }
                    else{
                        IO.println("Invalid credentials...Try Again");
                        break;
                    }
                }
                case 2 -> {
                    IO.println("sign up");
                    break;
                }
                case 3 -> {
                    IO.println("Password Reset");
                    break;
                }
                default -> {
                    IO.println("Invalid option,Try again!");
                    break;
                }
            }
        }
        sc.close();
    }
}
