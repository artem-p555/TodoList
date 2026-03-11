package com.todo.TodoList.TodoModel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodoController {
    @Autowired
    private TodoAPI todoAPI;

    @PostMapping("/todo/save")
    private Todo saveTodo(@RequestBody Todo todo){
        return todoAPI.save(todo);
    }

    @GetMapping("/todos/getAll")
    private List<Todo> getAllTodos(){
        return todoAPI.getAll();
    }

    @PutMapping("/todo/changeStatus")
    private Todo changeStatus(@RequestBody Todo todo){
        return todoAPI.changeStatus(todo);
    }
    @DeleteMapping("/todo/{id}")
    private void deleteTodo(@PathVariable int id){
         todoAPI.deleteTodo(id);
    }

    @GetMapping("/todos/getLinked/{user_id}")
    private List<Todo> getLinked(@PathVariable int user_id){
        return todoAPI.getLinked(user_id);
    }

    @PutMapping("/todo/changeName")
    private Todo changeName(@RequestBody Todo todo){
        return todoAPI.changeName(todo);
    }
}
