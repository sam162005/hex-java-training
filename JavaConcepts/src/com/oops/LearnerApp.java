package com.oops;
import com.oops.entity.Learner;
import com.oops.service.LearnerService;
import com.oops.enums.Plan;

public class LearnerApp {
    void main(){
        Learner l1=new Learner(1,"sam",Plan.BASIC);
        Learner l2=new Learner(2,"akshara",Plan.BASIC);
        Learner l3=new Learner(3,"harshitha",Plan.FREE);
        Learner l4=new Learner(4,"khalid",Plan.PREMIUM);
        Learner l5=new Learner(5,"pradeep",Plan.FREE);
        Learner[] arr=new Learner[]{l1,l2,l3,l4,l5};

        LearnerService learnerService=new LearnerService();
        for(Learner l:arr){
            IO.println(l.getId());
            IO.println(l.getName());
            IO.println("Monthly Plan: "+l.getPlan());
            IO.println("Monthly Fees: "+learnerService.monthlyFees(l.getPlan()));
            IO.println("Course Access: "+learnerService.courseAccess(l.getPlan()));
            IO.println("----------------------------------------------------");
        }

    }
}
