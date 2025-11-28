package com.example.ruangseduh.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.InputStream;

/*
This class is a Singleton class
It is to make sure that the system only open and close the same database connection.
The connection will only make once.
*/

public class DatabaseManager {
    private static DatabaseManager instance;  // Only one instance of database exists
    private SqlSessionFactory connection;
    /* sqlSessionFactory is the actual connection to the database,
       a bridge that connect the Java to the SQL database */

    // Private constructor, no other class can create this
    private DatabaseManager() {
        setupDatabaseConnection();
    }

    // Other class calls this to get the instance
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();  // Creates new instance if it doesn't exist
        }
        return instance;
    }

    // Sets up the database connection
    private void setupDatabaseConnection() {
        try {
            InputStream configFile = Resources.getResourceAsStream("mybatis-config.xml");
            //run the configFile which is mybatis-config.xml
            connection = new SqlSessionFactoryBuilder().build(configFile);
        } catch (Exception e) {
            throw new RuntimeException("Failed to setup the database connection", e);
        }
    }

    // Gives the database connection
    public SqlSession getConnection() {
        return connection.openSession();
    }
}
