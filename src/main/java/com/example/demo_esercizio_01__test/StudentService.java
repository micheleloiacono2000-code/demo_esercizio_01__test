package com.example.demo_esercizio_01__test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;

    public boolean existById(Long id) {
        return studentRepository.existsById(id);
    }

    public StudentEntity save(StudentEntity carEntity) {
        return studentRepository.save(carEntity);
    }

    public StudentEntity findById(Long id) {
        if (existById(id)) {
            StudentEntity studentEntity = studentRepository.findById(id).get();
            return studentEntity;
        }
        return null;
    }

    public List<StudentEntity> findAllStudent() {
        return studentRepository.findAll();
    }

    public void deleteStudent(Long id) {
        findById(id);
        studentRepository.deleteById(id);
    }

    public void deleteAllStudent() {
        studentRepository.deleteAll();
    }

    public StudentEntity updateIsWorking(long id, boolean isWorking) {
        if (existById(id)) {
            StudentEntity studentEntity = studentRepository.findById(id).get();
            studentEntity.setWorking(isWorking);
            return studentEntity;
        }
        return new StudentEntity();
    }
}
