package com.hms.model;

public class Doctor {
    private int doctorId;
    private String name;
    private String specialization;
    private String email;
    private String phone;
    private int userId; // Links to users table

    // Constructors
    public Doctor() {}

    public Doctor(int doctorId, String name, String specialization, String email, String phone, int userId) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
        this.userId = userId;
    }

    // Getters and Setters
    public int getDoctorId() { 
    	return doctorId; 
    	}
    public void setDoctorId(int doctorId) {
    	this.doctorId = doctorId; 
    	}

    public String getName() { 
    	return name; 
    	}
    public void setName(String name) { 
    	this.name = name; 
    	}

    public String getSpecialization() { 
    	return specialization; 
    	}
    public void setSpecialization(String specialization) { 
    	this.specialization = specialization;
    	}

    public String getEmail() { 
    	return email; 
    	}
    public void setEmail(String email) { 
    	this.email = email;
    	}

    public String getPhone() { 
    	return phone;
    	}
    public void setPhone(String phone) {
    	this.phone = phone; 
    	}

    public int getUserId() {
    	return userId; 
    	}
    public void setUserId(int userId) {
    	this.userId = userId; 
    	}
}

