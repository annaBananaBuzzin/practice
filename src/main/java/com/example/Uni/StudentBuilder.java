package com.example.Uni;

import java.util.Date;
import java.util.List;

public class StudentBuilder {

    private String name;
    private Date dob;
    // Set would be an improvement
    private List<Course> courses;
    // Set would be an improvement
    private List<Society> societies;

    public StudentBuilder(String name, Date dob) {
        this.name = name;
        this.dob = dob;
        this.courses = List.of();
        this.societies = List.of();
    }

    public StudentBuilder(Student student) {
        this.name = student.getNAME();
        this.dob = student.getDOB();
        this.courses = student.getCourses();
        this.societies = student.getSocieties();
    }

    public static StudentBuilder createNewStudent(String name, Date dob){
        return new StudentBuilder(name, dob);
    }

    public static StudentBuilder updateStudent(Student student){
        return new StudentBuilder(student);
    }

    public StudentBuilder updateName(String name) {
        this.name = name;
        return this;
    }

    public StudentBuilder addCourse(Course course) {
        this.courses.add(course);
        return this;
    }

    public StudentBuilder addCourse(List<Course> courses) {
        this.courses.addAll(courses);
        return this;
    }

    public StudentBuilder removeCourse(Course course) {
        // check course exists to delete
        this.courses.remove(course);
        return this;
    }

    public StudentBuilder addSociety(Society society) {
        this.societies.add(society);
        return this;
    }

    public StudentBuilder addSociety(List<Society> societies) {
        this.societies.addAll(societies);
        return this;
    }

    public StudentBuilder removeSociety(Society society) {
        // check society exists to delete 
        this.societies.remove(society);
        return this;
    }
    
    public Student build(){
        return new Student(name, dob, courses, societies);
    }
    
}
