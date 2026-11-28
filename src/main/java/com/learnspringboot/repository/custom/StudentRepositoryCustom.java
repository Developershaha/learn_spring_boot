package com.learnspringboot.repository.custom;

import com.learnspringboot.entity.Student;

import java.util.List;

public interface StudentRepositoryCustom {
    List<Student> findStudentCustom();
}
