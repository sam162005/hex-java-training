package com.main;

import com.controller.AuthController;
import com.controller.ReviewsController;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialsException;

import java.util.Scanner;

public class LMSApp {
    void main(){
        Scanner sc = new Scanner(System.in);
        AuthController authController=new AuthController();
        ReviewsController reviewsController=new ReviewsController();
        while(true){
            authController.displayMenu();
            int input = sc.nextInt();
            if(input == 4 )
                break;
            switch(input){
                case 1-> {
                   authController.login();
                }
                case 2-> {
                    authController.signUp();
                    IO.println("Signup success,please login");
                }
                case 3->{
                    reviewsController.process();
                }
                default-> {}
            }
        }
        sc.close();
    }
}