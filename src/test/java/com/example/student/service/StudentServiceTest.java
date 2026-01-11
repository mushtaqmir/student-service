package com.example.student.service;

import com.example.student.dto.StudentRequest;
import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    @Test
    void shouldCreateStudent() {
        StudentRequest request = new StudentRequest();
        request.setStudentId("S1001");
        request.setStudentName("Test");
        request.setGrade("3");
        request.setMobileNumber("123");
        request.setSchoolName("School");

        when(repository.save(any(Student.class))).thenAnswer(i -> i.getArgument(0));

        var response = service.create(request);

        assertThat(response.getStudentId()).isEqualTo("S1001");
        verify(repository).save(any(Student.class));
    }

    @Test
    void shouldGetStudentByStudentId() {
        Student student = new Student();
        student.setStudentId("S1001");

        when(repository.findByStudentId("S1001"))
                .thenReturn(Optional.of(student));

        var response = service.getByStudentId("S1001");

        assertThat(response.getStudentId()).isEqualTo("S1001");
    }
}
