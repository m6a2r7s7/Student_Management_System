package org.example.dao;
import org.example.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Studentdao {
    private final Statement statement;

    public Studentdao(Statement statement) {
        this.statement = statement;
    }

    public Student AddStudent(int id, String firstName, String lastName, String email) throws SQLException {
        Student res = new Student(id, firstName, lastName, email);
        String information = "('" + id + "', '" + firstName + "', '" + lastName + "', '" + email + "')";
        statement.execute("INSERT INTO student  VALUES" + information);
        return res;
    }

    public Student findById(int id) throws SQLException {
        ResultSet resultSet = statement.executeQuery("SELECT * FROM student WHERE id = " + id);
        if(resultSet.next()) {
            String firstName = resultSet.getString("first_name");
            String lastName = resultSet.getString("last_name");
            String email = resultSet.getString("uni_email");
            Student res = new Student(id, firstName, lastName, email);
            resultSet.close();
            return res;
        }
        else{
            System.out.println("Student not found or does not exist");
            resultSet.close();
            return null;
        }
    }
    public Student findByName(String firstName, String lastName) throws SQLException {
        ResultSet resultSet = statement.executeQuery("SELECT * FROM student WHERE first_name='" + firstName + "' AND last_name='" + lastName + "'");
        if(resultSet.next()) {
            int id = resultSet.getInt("id");
            String email = resultSet.getString("uni_email");
            Student res = new Student(id, firstName, lastName, email);
            resultSet.close();
            return res;
        }
        else{
            System.out.println("Student not found or does not exist");
            return null;
        }
    }

    public void DeleteById(int id) throws SQLException {
        statement.execute("DELETE FROM student_course WHERE student_id="+ id);
        statement.execute("DELETE FROM student WHERE id = " + id);
    }

    public List<Student> getAllStudents() throws SQLException {
        ResultSet resultSet = statement.executeQuery("SELECT * FROM student");
        List<Student> students = new ArrayList<>();
        while(resultSet.next()) {
            int id = resultSet.getInt("id");
            String firstName = resultSet.getString("first_name");
            String lastName = resultSet.getString("last_name");
            String email = resultSet.getString("uni_email");
            Student res = new Student(id, firstName, lastName, email);
            students.add(res);
        }
        resultSet.close();
        return students;
    }

}
