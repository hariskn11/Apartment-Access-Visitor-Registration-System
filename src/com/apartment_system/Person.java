package com.apartment_system;


public abstract class Person {
	protected String name;
	protected String pass;
	
	public Person(String name, String pass) {
	    this.name = name;
	    this.pass = pass;
	}
	public String getName() {
	    return name;
	}
	
	public abstract void displayDetails();
}
