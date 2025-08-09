package com.apartment_system;

import java.util.*;

public class Resident extends Person { //inherited from Person

	private static int id=1;
	private final int apartmentId;

	public Resident(String name, String pass) {
		super(name,pass); // call Person constructor
		this.apartmentId = id++;
	}

	public int getApartmentId() {
		return apartmentId;
	}

	public String getName() {
		return name;
	}
	
	public boolean verifyCredentials(String name, String pass) {
        return this.name.equals(name) && this.pass.equals(pass);
    }

    public boolean verifyPassword(String pass) {
        return this.pass.equals(pass);
    }
    
    public void displayVisitors(List<Visitor> visitors) {
        System.out.println("\n===== Your Visitors =====");
        boolean found = false;
        for (Visitor v : visitors) {
            if (v.getVisiting_resident_id() == this.apartmentId) {
            	v.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No visitors found.");
        }
    }
    
    @Override
    public void displayDetails() {
        System.out.println("Apartment ID: "+apartmentId+" | Name: "+name);
    }

}
