package org.example.dao;
import org.example.model.Course;

import java.sql.*;

public class CourseDao {
    private final Statement statement;
    public CourseDao(Statement statement) {
        this.statement = statement;
    }

    public Course AddCourse(int id, String title) throws SQLException {
        Course res = new Course(id, title);
        String information = "( '" + id + "', '" + title + "')";
        statement.execute("INSERT INTO course (id, title) VALUES " + information);
        return res;
    }

    public Course findById(int id) throws SQLException {
        ResultSet resultSet = statement.executeQuery("SELECT * FROM course WHERE id = " + id);
        if(resultSet.next()) {
            String title = resultSet.getString("title");
            return new Course(id, title);
        }
        System.out.println("No such Course exists");
        return null;
    }
    public Course findByTitle(String title) throws SQLException {
        ResultSet resultSet = statement.executeQuery("SELECT * FROM course WHERE title = '" + title + "'");
        if(resultSet.next()) {
            int id = resultSet.getInt("id");
            return new Course(id, title);
        }
        System.out.println("No such Course exists");
        return null;
    }
}
