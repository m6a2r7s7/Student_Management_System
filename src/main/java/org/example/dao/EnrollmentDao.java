package org.example.dao;
import org.example.model.Course;
import org.example.model.Student;

import java.sql.*;


public class EnrollmentDao {
    private final Statement statement;
    public EnrollmentDao(Statement statement){
        this.statement = statement;
    }

    public void assign(Student student, Course course) throws SQLException {
        String information = "(" + student.getId() + "," + course.getId() + ")";
        statement.execute("INSERT INTO student_course VALUES " + information);
        student.addCourse(course);
    }

    public void updateGrade(Student student, Course course, double grade) throws SQLException {
        statement.execute("UPDATE student_course SET grade=" + grade + " WHERE student_id=" + student.getId() +
                " AND course_id=" + course.getId());
        student.addCourse(course, grade);
    }

    public void unassign(Student student, Course course) throws SQLException {
        statement.execute("DELETE FROM student_course WHERE student_id=" + student.getId() + " AND course_id="  + course.getId());
        student.removeCourse(course);
    }
}
