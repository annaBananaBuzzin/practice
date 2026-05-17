package com.example.Uni;

import java.util.Date;
import java.util.List;

public class StudentAdministrationService {

    public Student createNewStudent(String name, Date dob){
        return StudentBuilder.createNewStudent(name, dob)
          .build();
    }

    public Student createNewStudent(String name, Date dob, List<Course> courses, List<Society> societies){
        return StudentBuilder.createNewStudent(name, dob)
        .addCourse(courses)
         .addSociety(societies)
         .build();
    }

    // private Student updateStudent(Student student, Function<> object){
    //     return StudentBuilder.updateStudent(student)
    //     .build();
    // }

    // public Student updateStudentName(Student student, String name){
    //     return updateStudent(student, StudentBuilder::updateName());
    // }

    public Student addCoursesForStudent(Student student, List<Course> courses){
        return StudentBuilder.updateStudent(student)
            .addCourse(courses)
            .build();
    }

    public Student removeCourseForStudent(Student student, Course course){
        return StudentBuilder.updateStudent(student)
            .removeCourse(course)
            .build();
    }

    public Student addSocietiesForStudent(Student student, List<Society> societies){
        return StudentBuilder.updateStudent(student)
            .addSociety(societies)
            .build();
    }

    public Student removeSocietyForStudent(Student student, Society society){
        return StudentBuilder.updateStudent(student)
            .removeSociety(society)
            .build();
    }

}
