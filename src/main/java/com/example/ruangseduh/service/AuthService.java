package com.example.ruangseduh.service;

import com.example.ruangseduh.mapper.UserMapper;
import com.example.ruangseduh.model.user.User;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.repository.user.AddUserCommand;
import com.example.ruangseduh.repository.user.DeleteUserCommand;
import com.example.ruangseduh.repository.user.UpdateUserCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    @Autowired
    private UserMapper userMapper;

    public User login(String username, String password) {
        User user = userMapper.getUserByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public void registerUser(User user) {
        Command command = new AddUserCommand(user);
        command.execute();
    }

    public boolean isUserRegistered(String username) {
        return userMapper.getUserByUsername(username) != null;
    }

    public List<User> getAllUsers() {
        return userMapper.getAllUsers();
    }

    public void deleteUserById(int id) {
        Command command = new DeleteUserCommand(id);
        command.execute();
    }

    public void updateUser(User user) {
        Command command = new UpdateUserCommand(user);
        command.execute();
    }

    public User getUserById(int id) {
        return userMapper.getUserById(id);
    }
}
