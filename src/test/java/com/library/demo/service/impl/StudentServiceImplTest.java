package com.library.demo.service.impl;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.library.demo.model.Student;
import com.library.demo.repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

	@Mock
	private StudentRepository studentRepository;

	@InjectMocks
	private StudentServiceImpl studentService;

	@Test
	void getStudentsReturnsRepositoryResult() {
		List<Student> students = Arrays.asList(new Student(1, "s1", 1, "b1"), new Student(2, "s2", 2, "b2"));
		when(studentRepository.findAll()).thenReturn(students);

		List<Student> result = studentService.getStudents();

		assertSame(students, result);
		verify(studentRepository).findAll();
	}

	@Test
	void addStudentDelegatesToRepositorySave() {
		Student student = new Student(1, "s1", 1, "b1");
		when(studentRepository.save(student)).thenReturn(student);

		Student result = studentService.addStudent(student);

		assertSame(student, result);
		verify(studentRepository).save(student);
	}
}
