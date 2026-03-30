package com.airtribe.learntrack.entity;

public class Trainer extends Person{
	
	@Override
	protected void getDisplayName() {
		System.out.print("Trainer name :"+ getFirstName() + " " +getLastName());
		
	}

}
