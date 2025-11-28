package com.example.ruangseduh.repository.user;

import com.example.ruangseduh.mapper.UserMapper;
import com.example.ruangseduh.model.user.User;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

public class AddUserCommand implements Command {
    private User user;

    public AddUserCommand(User user) {
        this.user = user;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            UserMapper mapper = session.getMapper(UserMapper.class);
            mapper.registerUser(user);
            session.commit();
        }finally{
            session.close();
        }
    }
}
