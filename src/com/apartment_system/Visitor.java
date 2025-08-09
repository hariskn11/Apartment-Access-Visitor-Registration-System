package com.apartment_system;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Visitor extends Person{
	private static int id=1;
	private final int visitorId;
	private final int visiting_resident_id;
	private final Date date;

	Visitor(String name, int vri, Date date) {
		super(name,null); // call Person constructor
		this.visitorId = id++;
		this.visiting_resident_id = vri;
		this.date=date;
	}

	public int getVisitorId() {
		return visitorId;
	}

	public int getVisiting_resident_id() {
		return visiting_resident_id;
	}

	public Date getDate() {
		return date;
	}

	public String getFormattedVisitDate() {
        return new SimpleDateFormat("dd-MM-yyyy").format(date);
    }

	@Override
    public void displayDetails() {
        System.out.println(
            "Visitor ID: "+visitorId+
            " | Name: "+name+
            " | Visiting Resident ID: "+visiting_resident_id+
            " | Date: "+getFormattedVisitDate()
        );
    }
}
