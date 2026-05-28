package com.example.demo_esercizio_01__test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    StudentService studentService;

    @PostMapping("/create")
    public StudentEntity createStudent(@RequestBody StudentEntity studentEntity) {

        return studentService.save(studentEntity);
    }

    @GetMapping("/getStudent/{id}")
    public StudentEntity student(@PathVariable Long id) {
        StudentEntity studentEntity = studentService.findById(id);
        return studentEntity;
    }

    @GetMapping("getAllStudent")
    public List<StudentEntity> listStudent(){
        return studentService.findAllStudent();
    }

    @PutMapping("/update/{id}/{name}/{surname}/{isWorking}")
    public StudentEntity updateStudent(@PathVariable  Long id,@PathVariable String name , @PathVariable String surname , @PathVariable boolean isWorking){
        StudentEntity studentEntity = studentService.findById(id);
        if(studentEntity.getName()== null || studentEntity.getName().isBlank()){
            return  new StudentEntity();
        }
        studentEntity.setName(name);
        studentEntity.setSurname(surname);
        studentEntity.setWorking(isWorking);
        return studentService.save(studentEntity);
    }

    @DeleteMapping("/deleteOne/{id}")
    public ResponseEntity<String> deleteOne(@PathVariable Long id){
        StudentEntity studentEntity = studentService.findById(id);
        if (studentEntity.getName()== null || studentEntity.getName().isBlank()){
            return ResponseEntity.status(404).body("non cancellato errore");
        }
        studentService.deleteStudent(id);
        return ResponseEntity.status(204).body("cancellato con successo");
    }

    @DeleteMapping("/deleteAll")
    public void deleteAll(){
        studentService.deleteAllStudent();
    }
    }
