package com.cts.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.cts.model.Student;

@Repository
public class StudentRepository {
	private final List<Student> students = new ArrayList<>();
	private long nextId = 1;

	public synchronized Student save(Student student) {
		student.setId(nextId++);
		students.add(student);
		return student;
	}

	public synchronized List<Student> findAll() {
		return new ArrayList<>(students);
	}

	public synchronized Optional<Student> findById(Long id) {
		return students.stream()
				.filter(student -> student.getId().equals(id))
				.findFirst();
	}

	public synchronized boolean existsByEmailIgnoreCase(String email) {
		return students.stream()
				.anyMatch(student -> student.getEmail().equalsIgnoreCase(email));
	}

	public synchronized void deleteById(Long id) {
		students.removeIf(student -> student.getId().equals(id));
	}
}