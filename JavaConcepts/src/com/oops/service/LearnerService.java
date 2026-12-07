package com.oops.service;
import com.oops.enums.Plan;


public class LearnerService {
      public double monthlyFees(Plan plan){
         return switch(plan){
             case FREE -> 0;
             case BASIC -> 499;
             case PREMIUM -> 999;
         };
      }
      public String courseAccess(Plan plan){
          switch(plan){
              case FREE:
                  return "Access to intro videos";
              case BASIC:
                  return "Acces to all courses";
              case PREMIUM:
                  return "Access to courses and live sessions";
              default:
                  return "Invalid plan";
          }
      }
}
