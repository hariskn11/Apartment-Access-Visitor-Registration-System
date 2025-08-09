package com.apartment_system;

import java.util.*;

class Admin {
	private static final String ADMIN_CODE = "admin123";

	public boolean authentication(String inputCode) {
		return ADMIN_CODE.equals(inputCode);
	}

	public void displayResidents(List<Resident> residents) {
	    System.out.println("\n===== All Residents =====");
	    if (residents.isEmpty()) {
	        System.out.println("No residents registered");
	        return;
	    }
	    for (Resident r : residents) {
	        r.displayDetails();
	    }
	}
	
	public void displayVisitors(List<Visitor> visitors) {
		System.out.println("\n===== All Visitors =====");
		if (visitors.isEmpty()) {
			System.out.println("No visitors registered");
			return;
		}
		for (Visitor v:visitors) {
			v.displayDetails();
		}
	}
}
