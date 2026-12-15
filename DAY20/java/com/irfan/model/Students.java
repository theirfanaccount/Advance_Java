package com.irfan.model;

public class Students {
	private String name;
	private String email;
	private String address;
	private String phoneNumber;
	
	public Students(String name, String email, String address, String phoneNumber) {
		super();
		this.name = name;
		this.email = email;
		this.address = address;
		this.phoneNumber = phoneNumber;
	}
	
	public Students() {
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	@Override
	public String toString() {
		return "Students [name=" + name + ", email=" + email + ", address=" + address + ", PhoneNumber=" + phoneNumber
				+ "]";
	}
	
	
}
