package com.todo.TodoList.UserModel;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void checkPass() {
        User user = new User();
        user.setPassword("123455");
        UserService userService = new UserService();
        String hashed = userService.HashPass(user.getPassword());
        String testPass = "111111";
        boolean result = userService.CheckPass(testPass, hashed);
        System.out.println(result);
    }
}