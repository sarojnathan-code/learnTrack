package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.Iterator;

import com.airtribe.learntrack.entity.Course;

public class CourseService {
	
	private ArrayList<Course> courses = new ArrayList<Course>();
	
	public void addCourse(Course course) {
		courses.add(course);
	}
	
	public void removeCourse(Course course) {
		courses.remove(course);
	}
	
	public void updateCourse(Course course) {
		for(int i=0;i<=courses.size();i++) {
			if(courses.get(i).equals(course)) {
				courses.add(i, course);
			}
		}
	}
	
	public void listCourses() {
		Iterator iterator = courses.iterator();
		while(iterator.hasNext()){
			Course course = (Course) iterator.next();
		    System.out.println(course.toString());
		}
	}
	
	public void changeCourseStatus(int id,boolean status) {
		Iterator iterator = courses.iterator();
		while(iterator.hasNext()){
			Course course = (Course) iterator.next();
		   if(course.getId()== id) {
			   course.setStatus(status);
		   }
		}
	}


}
