package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.Iterator;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class StudentService {
	
	private ArrayList<Student> students = new ArrayList<Student>();
	
	public void addStudent(Student student) {
		students.add(student);
	}
	
	public void removeStudent(Student student) {
	 students.remove(student);
	}
	
	public void updateStudent(Student student) {
		for(int i=0;i<=students.size();i++) {
			if(students.get(i).equals(student)) {
				students.add(i, student);
			}
		}
	}
	
	public void listStudents() {
		Iterator iterator = students.iterator();
		while(iterator.hasNext()){
			Student student = (Student) iterator.next();
		    System.out.println(student.toString());
		}
	}
	
	public void searchStudentById(int id) throws EntityNotFoundException {
		Iterator iterator = students.iterator();
		Student returnStudent = null;
		while(iterator.hasNext()){
			Student student = (Student) iterator.next();
			if(id == student.getId()) {
				returnStudent = student;
			}
		}
		if(returnStudent == null) {
			throw new EntityNotFoundException("Invalid Student ID");
		}else {
		System.out.println(returnStudent.toString());
		}
	}
	
	public void searchStudentById(String email) throws EntityNotFoundException {
		Iterator iterator = students.iterator();
		Student returnStudent = null;
		while(iterator.hasNext()){
			Student student = (Student) iterator.next();
			if(email == student.getEmail()) {
				returnStudent = student;
			}
		}
		if(returnStudent == null) {
			throw new EntityNotFoundException("Invalid Student emailId");
		}else {
		System.out.println(returnStudent.toString());
		}
	}
	
	public void deactivateStudent(int id) {
		Iterator iterator = students.iterator();
		Student returnStudent = null;
		while(iterator.hasNext()){
			Student student = (Student) iterator.next();
			if(id == student.getId()) {
				student.setActive(false);
			}
		}
	}
}
