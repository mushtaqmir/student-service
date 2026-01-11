package com.example.student.controller;

import com.example.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService service;

    @Test
    void shouldCreateStudent() throws Exception {
        Mockito.when(service.create(Mockito.any()))
                .thenReturn(new com.example.student.dto.StudentResponse());

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                  "studentId":"S1001",
                  "studentName":"Test",
                  "grade":"3",
                  "mobileNumber":"123",
                  "schoolName":"School"
                }
                """))
                .andExpect(status().isCreated());
    }
}
