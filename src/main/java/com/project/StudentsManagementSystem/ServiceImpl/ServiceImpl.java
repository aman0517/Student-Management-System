package com.project.StudentsManagementSystem.ServiceImpl;

import com.project.StudentsManagementSystem.entity.StudentEntity;
import com.project.StudentsManagementSystem.repository.StudentRepository;
import com.project.StudentsManagementSystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<StudentEntity> getAllStudents(){
        List<StudentEntity> list = studentRepository.findAll();
        return list;
    }

    @Override
    public StudentEntity saveStudent(StudentEntity studentEntity){
        return studentRepository.save(studentEntity);
    }

    @Override
    public StudentEntity getById(int id){
        return studentRepository.findById(id).get();
    }

    @Override
    public void deleteById(int id){
        studentRepository.deleteById(id);
    }
}
