package com.example.ruangseduh.repository.user;

import com.example.ruangseduh.mapper.UserMapper;
import com.example.ruangseduh.model.user.User;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class DeleteUserCommand implements Command {
    private int userId;

    public DeleteUserCommand(int userId) {
        this.userId = userId;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            UserMapper mapper = session.getMapper(UserMapper.class);
            mapper.deleteUserById(userId);
            session.commit();
        }finally {
            session.close();
        }
    }
}
