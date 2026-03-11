package com.todo.TodoList.UserModel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void getId() {
        User user = new User();
        user.setId(1);
        String result = String.valueOf(user.getId());
        Assertions.assertEquals("1", result);

    }

    @Test
    void setId() {
        User user = new User();
        user.setId(1);
        String result = String.valueOf(user.getId());
        Assertions.assertEquals("1", result);
    }

    @Test
    void getName() {
    }

    @Test
    void setName() {
        User user = new User();
        user.setName("Серега");
        String result = user.getName();
        Assertions.assertEquals("Серега", result);
    }

    @Test
    void getLogin() {
    }

    @Test
    void setLogin() {
        User user = new User();
        user.setLogin("aaa");
        String result = user.getLogin();
        Assertions.assertEquals("aaa", result);
    }

    @Test
    void getPassword() {
    }

    @Test
    void setPassword() {
        User user = new User();
        user.setPassword("111");
        String result = user.getPassword();
        Assertions.assertEquals("111", result);
    }
}