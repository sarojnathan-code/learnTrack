package com.airtribe.learntrack.entity;


public class Course {
	 	
	 private int id;
	 private String courseName;
	 private String description;
	 private int durationInWeeks;
	 private boolean status;
	 
	 
	 public Course() {
		super();
	}

	 


	 public Course(int id, String courseName, String description, int durationInWeeks, boolean status) {
		super();
		this.id = id;
		this.courseName = courseName;
		this.description = description;
		this.durationInWeeks = durationInWeeks;
		this.status = status;
	}


	 @Override
	    public String toString() {
	        return "Course ID: "+ getId()+ " Course Name :  " +getCourseName() + " Description : "+ getDescription() + " Duration In Weeks : "+ getDurationInWeeks() +" Is active: "+ isStatus();
	    }
		
		@Override
		public boolean equals(Object obj) {
			if(this == obj) return true;
			
			if(obj==null || getClass() != obj.getClass()) return false;
			
			Course course = (Course) obj;
			return id == course.getId();
			
		}
		


	 public int getId() {
		 return id;
	 }


	 public void setId(int id) {
		 this.id = id;
	 }


	 public String getCourseName() {
		 return courseName;
	 }


	 public void setCourseName(String courseName) {
		 this.courseName = courseName;
	 }


	 public String getDescription() {
		 return description;
	 }


	 public void setDescription(String description) {
		 this.description = description;
	 }


	 public int getDurationInWeeks() {
		 return durationInWeeks;
	 }


	 public void setDurationInWeeks(int durationInWeeks) {
		 this.durationInWeeks = durationInWeeks;
	 }

	 public boolean isStatus() {
		 return status;
	 }

	 public void setStatus(boolean status) {
		 this.status = status;
	 }


	 
	 
	 
	 
	 
}
