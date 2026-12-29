package org.example.model;
import java.util.HashMap;
import java.util.Map;

public class Student {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private HashMap<Course, Double> EnrolledCourses;

    public Student(int id, String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.EnrolledCourses = new HashMap<>();

        if(verifyEmail(email)){this.email = email;}
        else{throw new IllegalArgumentException(email);}
    }

    private boolean verifyEmail(String email) {
        return email.contains("@student.tuwien.ac.at");
    }

    public Map<Course, Double> getEnrolledCourses() {
        return EnrolledCourses;
    }

    public void addCourse(Course course){
        EnrolledCourses.put(course, 0.0);
    }

    public void addCourse(Course course, double grade){
        EnrolledCourses.put(course, grade);
    }

    public void removeCourse(Course course){
        EnrolledCourses.remove(course);
    }

    public double getAverageGrade(){
        if(this.EnrolledCourses.isEmpty()){return 0;}
        double res = 0;
        for(Map.Entry<Course, Double> entry : EnrolledCourses.entrySet()){
            res += entry.getValue();
        }
        return res/this.EnrolledCourses.size();
    }

    public int getId() {return id;}
    public String getFirstName() {return firstName;}
    public String getLastName() {return lastName;}
    public String getEmail() {return email;}

}
