package com.cts;

public class Address {
	private String flat;
	private String apartment;
	public Address(String flat, String apartment) {
		super();
		this.flat = flat;
		this.apartment = apartment;
	}
	public String getFlat() {
		return flat;
	}
	public void setFlat(String flat) {
		this.flat = flat;
	}
	public String getApartment() {
		return apartment;
	}
	public void setApartment(String apartment) {
		this.apartment = apartment;
	}
	
}
