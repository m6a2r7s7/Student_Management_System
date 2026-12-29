package org.example;

import org.example.dao.CourseDao;
import org.example.dao.Studentdao;
import org.example.dao.EnrollmentDao;
import org.example.db.Database;
import org.example.model.Course;
import org.example.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static final String RED = "\u001B[31m";
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String CYAN="\u001B[36m";

    public static void main( String[] args ) throws SQLException {
        Scanner sc = new Scanner(System.in);

        Database db = new Database();
        Studentdao SDao = new Studentdao(db.getStatement());
        CourseDao CDao = new CourseDao(db.getStatement());
        EnrollmentDao EDao = new EnrollmentDao(db.getStatement());

        System.out.println("Welcome to the Student Management System");

        while(true){
            System.out.println(GREEN+
                    "\n1.Add Student" +
                    "\n2.Show All Students" +
                    "\n3.Get student based on student ID" +
                    "\n4.Delete Student" +
                    "\n5.Get average Grade based on student ID" +
                    "\n6.Assign Student to the course" +
                    "\n7.Set grade based on student ID" +
                    "\n8.Exit"+RESET
            );

            System.out.println("Enter choice");

            int ch = sc.nextInt();
            int id;
            Student newStudent = null;
            Course newCourse = null;
            int courseID;
            double grade;

            switch (ch){
                case 1:
                    System.out.println("Add Student");
                    System.out.println("Enter student ID");
                    id = sc.nextInt();
                    System.out.println("Enter student first name");
                    String fname = sc.next();
                    System.out.println("Enter student last name");
                    String lname = sc.next();
                    System.out.println("Enter student Email");
                    String email = sc.next();
                    newStudent = SDao.AddStudent(id, fname, lname, email);
                    System.out.println("Student added successfully");
                    break;
                case 2:
                    System.out.println("Show All Students");
                    List<Student> allStudents = SDao.getAllStudents();
                    for(Student s: allStudents){
                        System.out.println("Student ID: "+s.getId() + ", First Name " + s.getFirstName() + ", Last Name " + s.getLastName()
                        + ", Email " + s.getEmail());
                    }
                    break;
                case 3:
                    System.out.println("Get student based on student ID");
                    System.out.println("Enter student ID");
                    id = sc.nextInt();
                    newStudent = SDao.findById(id);
                    if(newStudent != null){
                        System.out.println("Student found successfully");
                        System.out.println("Student ID: "+newStudent.getId() + ", First Name " + newStudent.getFirstName() + ", Last Name " + newStudent.getLastName()
                                + ", Email " + newStudent.getEmail());
                    }
                    break;
                case 4:
                    System.out.println("Delete student based on student ID");
                    System.out.println("Enter student ID:");
                    id = sc.nextInt();
                    SDao.DeleteById(id);
                    System.out.println("Student deleted successfully");
                    break;
                case 5:
                    System.out.println("Get average Grade based on student ID");
                    System.out.println("Enter student ID:");
                    id = sc.nextInt();
                    newStudent = SDao.findById(id);
                    System.out.println("Average Grade of the Student " + newStudent.getId() + "is: " + newStudent.getAverageGrade());
                    break;
                case 6:
                    System.out.println("Assign Student to the course");
                    System.out.println("Enter student ID:");
                    id = sc.nextInt();
                    newStudent = SDao.findById(id);
                    System.out.println("Enter course ID:");
                    courseID = sc.nextInt();
                    newCourse = CDao.findById(courseID);
                    EDao.assign(newStudent, newCourse);
                    System.out.println("Course assigned successfully");
                    break;
                case 7:
                    System.out.println("Set grade based on student ID");
                    System.out.println("Enter student ID:");
                    id = sc.nextInt();
                    newStudent = SDao.findById(id);
                    System.out.println("Enter Course ID:");
                    courseID = sc.nextInt();
                    newCourse = CDao.findById(courseID);
                    System.out.println("Enter grade:");
                    grade = sc.nextDouble();
                    EDao.updateGrade(newStudent, newCourse, grade);
                    System.out.println("Course updated successfully");
                    break;
                case 8:
                    System.out.println("Thank you!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Please enter valid choice..");
                    break;
            }
        }



    }
}

