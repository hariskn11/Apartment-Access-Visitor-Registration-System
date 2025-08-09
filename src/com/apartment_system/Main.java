package com.apartment_system;

import java.util.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Main {
	
	static ArrayList<Resident> res_detail = new ArrayList<>();
	static ArrayList<Visitor> vis_detail = new ArrayList<>();
	static final Admin admin=new Admin();
	
	static Scanner scan=new Scanner(System.in);
	
	public static void main(String[] args) {
		
		while (true) {
			displayMenu();
			try {
				int option=scan.nextInt();
				scan.nextLine();
				switch(option) {
					case 1 -> handleAdmin();
					case 2 -> handleResident();
					case 3 -> handleVisitor();
					case 0 -> {
						System.out.println("Exiting system.. Goodbye!");
						return;
					}
					default -> System.out.println("Invalid option");
				}
			}
			catch(InputMismatchException  e) {
				System.out.println("Please enter a number only!");
				scan.nextLine();
			}
			
		}
	}
	
	public static void displayMenu() {
		System.out.println("\n===== Apartment Visitor Management System =====");
		System.out.println("1 -> Admin");
		System.out.println("2 -> Resident");
		System.out.println("3 -> Visitor");
		System.out.println("0 -> Exit");
		System.out.print("Enter the option no.:");
	}
	
	public static void handleAdmin() {
		System.out.print("Name:");
		String name = scan.nextLine();
		System.out.print("Pass:");
		String pass = scan.next();
		boolean isValidResident = false;
		for (Resident r : res_detail) {
		    if (r.verifyCredentials(name, pass)) {
		    	isValidResident = true;
		        break;
		    }
		}

		if (isValidResident) {
			System.out.print("Admin code:");
			String adminCode = scan.next();
			if (admin.authentication(adminCode)) {
				adminMenu();
			}
			else {
				System.out.println("Invalid admin code!");
			}
		} 
		else {
			System.out.println("Incorrect name or password!");
		}
	}
	
	public static void adminMenu() {
		while (true) {
			System.out.println("\n===== Admin Menu =====");
			System.out.println("1 -> View resident's detail");
			System.out.println("2 -> View visitor's detail");
			System.out.println("0 -> Logout");
			System.out.print("Enter your option:");
			
			int choice=scan.nextInt();
			scan.nextLine();
			
			switch(choice) {
				case 1 -> admin.displayResidents(res_detail);
				case 2 -> admin.displayVisitors(vis_detail);
				case 0 -> {return;}
				default -> System.out.println("Invalid choice!");
			}
		}
	}
	
	public static void handleResident() {
		System.out.println("1 -> Sign_up");
		System.out.println("2 -> Login");
		System.out.print("Enter your option:");
		int choice = scan.nextInt();
		scan.nextLine();
		switch(choice) {
			case 1 -> residentSignUp();
			case 2 -> residentLogin();
			default -> System.out.println("Invalid choice!");
		}
	}
	
	public static void residentSignUp() {
		System.out.print("Name:");
		String name = scan.nextLine();
		System.out.print("Pass:");
		String pass = scan.next();
		Resident res = new Resident(name, pass);
		res_detail.add(res);
		System.out.println("Registraction successful! Your apartment ID: "+res.getApartmentId());
	}
	
	private static void residentLogin() {
	    System.out.print("Apartment ID: ");
	    int id = scan.nextInt();
	    System.out.print("Password: ");
	    String pass = scan.next();
	    Resident foundResident = null;
	    for (Resident r : res_detail) {
	        if (r.getApartmentId() == id) {
	            foundResident = r;
	            break;
	        }
	    }
	    if (foundResident == null) {
	        System.out.println("Resident not found!");
	    } else if (foundResident.verifyPassword(pass)) {
	        residentMenu(foundResident);
	    } else {
	        System.out.println("Incorrect password!");
	    }
	}

	public static void residentMenu(Resident resident) {
		while (true) {
			System.out.println("\n===== Resident Menu =====");
            System.out.println("1 -> View my visitors");
            System.out.println("0 -> Logout");
            System.out.print("Enter your choice:");
            
            int choice=scan.nextInt();
            scan.nextLine();
            switch(choice) {
	            case 1 -> resident.displayVisitors(vis_detail);
	            case 0 -> {return;}
	            default -> System.out.println("Invalid choice!");
            }
		}
	}
	
	public static void handleVisitor() {
		System.out.print("Name:");
		String name = scan.nextLine();
		System.out.print("Visiting resident id:");
		int vri = scan.nextInt();
		scan.nextLine();
		System.out.print("Visiting resident name:");
		String vrn = scan.nextLine();
		
		Resident foundResident=null;
		for (Resident r:res_detail) {
			if (r.getApartmentId()==vri && r.getName().equals(vrn)) {
				foundResident=r;
				break;
			}
		}
		if (foundResident != null) {
	        registerVisitor(name, foundResident);
	    } else {
	        System.out.println("Resident not found!");
	    }
	}
	
	public static void registerVisitor(String visitorName, Resident resident) {
		System.out.print("Enter visit date (dd-MM-yyyy): ");
        String dateStr = scan.next();

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Date visitDate = sdf.parse(dateStr);
            Date today = sdf.parse(sdf.format(new Date()));
            
            if (visitDate.before(today)) {
                System.out.println("Visit date cannot be in the past!");
                return;
            }

            if (isVisitorLimitReached(visitDate)) {
                System.out.println("Visitor limit reached for this date!");
                return;
            }

            if (isDuplicateVisitor(visitorName, resident.getApartmentId(), visitDate)) {
                System.out.println("You're already registered to visit this resident on this date!");
                return;
            }
            Visitor visitor = new Visitor(visitorName, resident.getApartmentId(), visitDate);
            vis_detail.add(visitor);
            System.out.println("Visitor registration successful! Your visitor ID: "+visitor.getVisitorId());
        } 
        catch (ParseException e) {
            System.out.println("Invalid date format. Please use dd-MM-yyyy");
        }
    }
	
	private static boolean isVisitorLimitReached(Date visitDate) {
		int capacity = 0;
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
	    
	    for (Visitor v : vis_detail) {
	        if (sdf.format(v.getDate()).equals(sdf.format(visitDate))) {
	            capacity++;
	        }
	    }
		return capacity >= 2;
	}
	
	private static boolean isDuplicateVisitor(String name, int residentId, Date date) {
	    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
	    String targetDate = sdf.format(date);
	    for (Visitor v : vis_detail) {
	        if (v.getVisiting_resident_id() == residentId &&
	            v.getName().equalsIgnoreCase(name) &&
	            sdf.format(v.getDate()).equals(targetDate)) {
	            return true;
	        }
	    }
	    return false;
	}

}
