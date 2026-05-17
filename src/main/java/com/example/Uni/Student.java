package com.example.Uni;

import java.util.Date;
import java.util.List;

public class Student {

    private final String NAME;
    private final Date DOB;
    private final List<Course> COURSES;
    private final List<Society> SOCIETIES;
    
    // could add a protection to this
    // so can only be called by builder
    public Student(String name, Date dob, List<Course> courses, List<Society> societies) {
        NAME = name;
        DOB = dob;
        COURSES = courses;
        SOCIETIES = societies;
    }
    
    public String getNAME() {
        return NAME;
    }
    public Date getDOB() {
        return DOB;
    }

    public List<Course> getCourses() {
        return COURSES;
    }

    public List<Society> getSocieties() {
        return SOCIETIES;
    }
    
    
}
