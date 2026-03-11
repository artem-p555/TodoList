package com.todo.TodoList.UserModel;

import org.junit.jupiter.api.Test;
import org.mindrot.jbcrypt.BCrypt;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTestHash {

    @Test
    void hashPass() {
        User user = new User();
        user.setPassword("12345");
        UserService userService = new UserService();
        String hashed = userService.HashPass(user.getPassword());
        System.out.println(hashed);

    }
}