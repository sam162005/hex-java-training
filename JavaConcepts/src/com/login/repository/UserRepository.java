package com.login.repository;
import com.login.entity.User;
import com.login.enums.Role;

public class UserRepository {
    public User[] getAllUsers() {
        User u1 = new User(1, "sam", "sam16", Role.LEARNER, true);
        User u2 = new User(2, "akshara", "akshara17", Role.LEARNER, true);
        User u3 = new User(3, "joshua", "joshua26", Role.INSTRUCTOR, false);
        User[] userArr = new User[]{u1, u2, u3};
        return userArr;
    }
}
