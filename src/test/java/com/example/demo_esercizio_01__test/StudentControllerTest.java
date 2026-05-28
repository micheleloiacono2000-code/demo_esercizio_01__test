package com.example.demo_esercizio_01__test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
    }

    @Test
    void testCreateStudent() throws Exception {
        StudentEntity s = new StudentEntity("Mario", "Rossi", false);

        mockMvc.perform(post("/student/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(s)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Mario"));
    }

    @Test
    void testGetAllStudents() throws Exception {
        studentRepository.save(new StudentEntity("Mario", "Rossi", false));

        mockMvc.perform(get("/student/getAllStudent"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void testGetById() throws Exception {
        StudentEntity saved = studentRepository.save(new StudentEntity("Luigi", "Verdi", true));

        mockMvc.perform(get("/student/getStudent/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Luigi"));
    }

    @Test
    void testGetByIdNotFound() throws Exception {
        mockMvc.perform(get("/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdate() throws Exception {
        StudentEntity saved = studentRepository.save(new StudentEntity("Luigi", "Verdi", false));

        mockMvc.perform(put("/student/update/" + saved.getId() + "/Luca/Verdi/false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Luca"));
    }



    @Test
    void testDelete() throws Exception {
        StudentEntity saved = studentRepository.save(new StudentEntity("Mario", "Rossi", false));

        mockMvc.perform(delete("/student/deleteOne/" + saved.getId()))
                .andExpect(status().isNoContent());
    }
}
