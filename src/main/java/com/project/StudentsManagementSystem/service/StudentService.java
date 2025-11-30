package com.project.StudentsManagementSystem.service;

import com.project.StudentsManagementSystem.entity.StudentEntity;

import java.util.List;

public interface StudentService {
    public List<StudentEntity> getAllStudents();

    public StudentEntity saveStudent(StudentEntity studentEntity);

    public StudentEntity getById(int id);

    public void deleteById(int id);
}
