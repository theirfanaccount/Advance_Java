package com.irfan.model;


/** Model (POJO) class representing one row of student_details table. */
public class Student {
    private int id;
    private String name;
    private String email;
    private String rollNumber;
    private String registrationNumber;
    private String branch;
    private int year;
    private int semester;
    private String password;
    public Student( String name, String email, String rollNumber, String registrationNumber, String branch,
			int year, int semester, String password) {
		super();
		this.name = name;
		this.email = email;
		this.rollNumber = rollNumber;
		this.registrationNumber = registrationNumber;
		this.branch = branch;
		this.year = year;
		this.semester = semester;
		this.password = password;
	}
	private int failedAttempts;
    private boolean blocked;

    public Student() { }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }

    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }
}
