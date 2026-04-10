package com.todo.TodoList.UserModel;

import com.todo.TodoList.TodoModel.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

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

    @GetMapping("/user/getTodos")
    public List<Todo> getTodos(User user){
        return userService.getAllT(user);
    }
}
