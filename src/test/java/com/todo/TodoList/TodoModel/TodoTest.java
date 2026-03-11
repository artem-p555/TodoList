package com.todo.TodoList.TodoModel;

import com.todo.TodoList.UserModel.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TodoTest {

    @Test
    void getUser() {
        User user = new User();
        Todo todo = new Todo();
        todo.setUser(user);
        User result = todo.getUser();
        Assertions.assertInstanceOf(User.class, result);
    }

    @Test
    void setUser() {
    }
}