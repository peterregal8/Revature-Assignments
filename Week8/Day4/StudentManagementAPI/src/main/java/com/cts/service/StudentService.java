package com.cts.service;

import java.util.List;
import java.util.regex.Pattern;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cts.model.Student;
import com.cts.repository.StudentRepository;

@Service
public class StudentService {
	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

	private final StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public synchronized Student addStudent(Student student) {
		validateStudent(student);

		if (studentRepository.existsByEmailIgnoreCase(student.getEmail())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email address already exists");
		}

		Student newStudent = new Student(null, student.getName(), student.getAge(), student.getEmail());
		return studentRepository.save(newStudent);
	}

	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	public Student getStudentById(Long id) {
		return studentRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
	}

	public void deleteStudent(Long id) {
		getStudentById(id);
		studentRepository.deleteById(id);
	}

	private void validateStudent(Student student) {
		if (student == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Student request is required");
		}

		String name = student.getName();
		if (name == null || name.isBlank() || name.length() < 3 || name.length() > 30) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Name is required and must contain 3 to 30 characters");
		}

		Integer age = student.getAge();
		if (age == null || age < 18 || age > 60) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Age must be between 18 and 60");
		}

		String email = student.getEmail();
		if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A valid email address is required");
		}
	}
}