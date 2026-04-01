package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.Iterator;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class EnrollmentService {
	
private ArrayList<Enrollment> enrollments = new ArrayList<Enrollment>();
	
	public void addEnrollment(Enrollment enrollment) {
		enrollments.add(enrollment);
	}
	
	public void removeEnrollment(Enrollment enrollment) {
		enrollments.remove(enrollment);
	}
	
	public void updateEnrollment(Enrollment enrollment) {
		for(int i=0;i<=enrollments.size();i++) {
			if(enrollments.get(i).equals(enrollment)) {
				enrollments.add(i, enrollment);
			}
		}
	}
	
	public void listenrollments() {
		Iterator iterator = enrollments.iterator();
		while(iterator.hasNext()){
			Enrollment student = (Enrollment) iterator.next();
		    System.out.println(student.toString());
		}
	}
	
	public void getEnrollmentByStudentId(int studentId) {
		Iterator iterator = enrollments.iterator();
		while(iterator.hasNext()){
			Enrollment enrollment = (Enrollment) iterator.next();
			if(enrollment.getStudentId() == studentId) {
				System.out.println(enrollment.toString());
			} 
		}
	}
	
	public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus status) throws EntityNotFoundException {
		Iterator iterator = enrollments.iterator();
		while(iterator.hasNext()){
			Enrollment enrollment = (Enrollment) iterator.next();
			if(enrollment.getStudentId() == enrollmentId) {
				enrollment.setStatus(status);
			}else {
				throw new EntityNotFoundException("Invalid Student ID");
			}
		    
		}
	}
	
}
