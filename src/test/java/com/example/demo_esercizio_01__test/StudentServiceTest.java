package com.example.demo_esercizio_01__test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
    }

    @Test
    void testSave() {
        StudentEntity s = new StudentEntity("Mario", "Rossi", false);
        StudentEntity saved = studentService.save(s);
        assertNotNull(saved.getId());
        assertEquals("Mario", saved.getName());
    }

    @Test
    void testFindAll() {
        studentRepository.save(new StudentEntity("Mario", "Rossi", false));
        studentRepository.save(new StudentEntity("Luigi", "Verdi", true));
        assertEquals(2, studentService.findAllStudent().size());
    }

    @Test
    void testFindById() {
        StudentEntity saved = studentRepository.save(new StudentEntity("Mario", "Rossi", false));
        StudentEntity found = studentService.findById(saved.getId());
        assertEquals("Mario", found.getName());
    }

    @Test
    void testFindByIdNotFound() {
        StudentEntity found = studentService.findById(999L);
        assertNull(found);
    }

    @Test
    void testUpdateIsWorking() {
        StudentEntity saved = studentRepository.save(new StudentEntity("Mario", "Rossi", false));
        StudentEntity updated = studentService.updateIsWorking(saved.getId(), true);
        assertTrue(updated.isWorking());
    }


}
