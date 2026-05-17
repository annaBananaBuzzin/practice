package com.example.Uni;

import java.util.List;

// Using as cheat DB whoops 
public class University {

    public List<Student> students; 

    public void addStudents(List<Student> students){
        students.addAll(students);
    }

    public List<Student> getStudents() {
        return students;
    }

}
