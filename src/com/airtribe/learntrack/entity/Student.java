package com.airtribe.learntrack.entity;

public class Student extends Person{
	
	public Student(int id, String firstName, String lastName, String email,String batch, boolean active) {
		super(id,firstName,lastName,email);
		this.batch = batch;
		this.active = active;
	}

	private String batch;
	private boolean active;
	
	
	
	public String getBatch() {
		return batch;
	}
	public void setBatch(String batch) {
		this.batch = batch;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	@Override
	protected void getDisplayName() {
		System.out.print("Student name :"+ getFirstName() + " " +getLastName());
		
	}
	
	@Override
    public String toString() {
        return "Student ID: "+ getId()+ " Student Name :  " +getFirstName() +" "+ getLastName() + " Email : "+ getEmail() + " Batch : "+ getBatch() +" Is active: "+ isActive();
    }
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj) return true;
		
		if(obj==null || getClass() != obj.getClass()) return false;
		
		Student student = (Student) obj;
		return id == student.getId();
		
	}
	
	

}
