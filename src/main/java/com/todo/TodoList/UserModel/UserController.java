package com.todo.TodoList.UserModel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/user/save")
    public User save(@RequestBody User user){
        return userService.save(user);
    }

    @PostMapping("/user/check")
    public ArrayList<User> check(@RequestBody User user){
        return  userService.checkUser(user);
    }

    @PutMapping("/user/changePassword")
    public User change(@RequestBody User user){
        return userService.changePass(user);
    }
}
