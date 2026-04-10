package com.todo.TodoList.UserModel;
import com.todo.TodoList.TodoModel.Todo;
import jakarta.transaction.Transactional;
import org.mindrot.jbcrypt.BCrypt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public User save(User user){
        String password = user.getPassword();
        String hashedPassword = HashPass(password);
        user.setPassword(hashedPassword);
        userRepository.save(user);
        return user;
    }

    public String HashPass(String password){
        String hashPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));
        CheckPass(password, hashPassword);
        return hashPassword;
    }
    public boolean CheckPass(String password, String hashedPassword){
        return BCrypt.checkpw(password, hashedPassword);
    }

    //fixed
    public ArrayList<User> checkUser(User user){
        ArrayList<User> listOfUsers = (ArrayList<User>) userRepository.findAll();
        ArrayList<User> verifiedUser = new ArrayList<>();
        String password = user.getPassword();
        String login = user.getLogin();
        for (User user1: listOfUsers){
            if (BCrypt.checkpw(password, user1.getPassword()) && login.equals(user1.getLogin())) {
                verifiedUser.add(user1);
            }
        }
        return verifiedUser;
    }
    @Transactional
    public User changePass(User user){
        String hashedPass = HashPass(user.getPassword());
        int id = user.getId();
        userRepository.updatePassword(id, hashedPass);
        return user;
    }

    public List<Todo> getAllT(User user){
        return user.getTodos();
    }




}
