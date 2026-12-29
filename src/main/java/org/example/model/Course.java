package org.example.model;

public class Course {
    private int id;
    private String title;

    public Course(int id, String title) {
        this.id = id;
        this.title = title;
    }
    public int getId() {return id;}
    public String getTitle() {return title;}

    public boolean equals(Course course) {
        return id == course.getId();
    }
    public int hashCode() {
        return id;
    }
}
