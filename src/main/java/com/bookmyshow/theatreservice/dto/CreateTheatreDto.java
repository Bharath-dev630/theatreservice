package com.bookmyshow.theatreservice.dto;

import com.bookmyshow.theatreservice.entity.Address;

import jakarta.persistence.Column;
import jakarta.persistence.OneToOne;

public class CreateTheatreDto {
	
	private String name;

    private String description;

    private String city;
    
    private long contactnumber;

    private String email;

    private int totalscreens;
   
    @OneToOne
    private Address address;

	public CreateTheatreDto() {
		super();
	}

	public CreateTheatreDto(String name, String description, String city, long contactnumber, String email,
			int totalscreens, Address address) {
		super();
		this.name = name;
		this.description = description;
		this.city = city;
		this.contactnumber = contactnumber;
		this.email = email;
		this.totalscreens = totalscreens;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public long getContactnumber() {
		return contactnumber;
	}

	public void setContactnumber(long contactnumber) {
		this.contactnumber = contactnumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getTotalscreens() {
		return totalscreens;
	}

	public void setTotalscreens(int totalscreens) {
		this.totalscreens = totalscreens;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
    
    
}
