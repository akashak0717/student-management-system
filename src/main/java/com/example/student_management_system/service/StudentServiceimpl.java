package com.example.student_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.student_management_system.entity.Student;
import com.example.student_management_system.repository.StudentRepository;

@Service
public class StudentServiceimpl implements StudentService {
	
	@Autowired
	private StudentRepository repo;
	
	public void StudentServiceImpl(StudentRepository repo) {
		this.repo = repo;
	}
	
	public List<Student> getAllStudents() {
		return repo.findAll();
	}

	public Student saveStudent(Student student) {
		return repo.save(student);
	}

	@Override
	public Student getStudentById(Long id) {
		return repo.findById(id).get();
	}

	@Override
	public Student updateStudent(Student student) {
		return repo.save(student);
	}

	@Override
	public void deleteStudentById(Long id) {
		repo.deleteById(id);
		
	}
	
	
	
}
