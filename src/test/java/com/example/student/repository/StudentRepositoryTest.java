package com.example.student.repository;

import com.example.student.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository repository;

    @Test
    void shouldFindStudentByStudentId() {
        Student student = new Student();
        student.setStudentId("S1001");
        student.setStudentName("Test");
        student.setGrade("3");
        student.setMobileNumber("123456789");
        student.setSchoolName("Test School");

        repository.save(student);

        assertThat(repository.findByStudentId("S1001")).isPresent();
    }
}
