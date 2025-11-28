package com.example.ruangseduh.mapper;

import com.example.ruangseduh.model.user.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    User getUserByUsername(String username);
    User getUserById(int id);
    void registerUser(User user);
    List<User> getAllUsers();
    void deleteUserById(int id);
    void updateUser(User user);
}
