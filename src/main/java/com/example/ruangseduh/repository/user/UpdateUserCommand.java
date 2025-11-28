package com.example.ruangseduh.repository.user;

import com.example.ruangseduh.mapper.UserMapper;
import com.example.ruangseduh.model.user.User;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class UpdateUserCommand implements Command {
    private User user;

    public UpdateUserCommand(User user) {
        this.user = user;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            UserMapper userMapper = session.getMapper(UserMapper.class);
            userMapper.updateUser(user);
            session.commit();
        }finally {
            session.close();
        }
    }
}
