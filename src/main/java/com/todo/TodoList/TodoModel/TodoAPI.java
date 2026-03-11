package com.todo.TodoList.TodoModel;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service
public class TodoAPI {
    @Autowired
    private TodoRepository todoRep;


    public Todo save(Todo todo){
        return todoRep.save(todo);
    }

    public List<Todo> getAll(){
        return (List<Todo>) todoRep.findAll();
    }
    @Transactional
    public Todo changeStatus(Todo todo){
        int id = todo.getId();
        boolean status = todo.isStatus();
        todoRep.updateStatus(id, status);
        return todo;
    }

    public void deleteTodo(int id){
        todoRep.deleteById(id);
    }

    public List<Todo> getLinked(int user_id){
        return todoRep.getLinked(user_id);
    }
    @Transactional
    public Todo changeName(Todo todo){
        int id = todo.getId();
        String name = todo.getName();
        String description = todo.getDescription();

        if (!name.isEmpty() && !description.isEmpty()) {
            todoRep.updateName(id, name);
            todoRep.updateDescription(id, description);
        } else if (!name.isEmpty()) {
            todoRep.updateName(id, name);
        } else if (!description.isEmpty()) {
            todoRep.updateDescription(id, description);
        }


        return todo;
    }
}
