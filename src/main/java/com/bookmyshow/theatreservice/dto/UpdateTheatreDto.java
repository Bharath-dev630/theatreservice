package com.bookmyshow.theatreservice.dto;

import java.util.List;

import com.bookmyshow.theatreservice.entity.Show;

public class UpdateTheatreDto {
	
	private long id;
	
	private String name;

    private String description;

    private String city;
    
    private long contactnumber;

    private String email;

    private int totalscreens;

    private String status;
   
    private String address;
    
    private List<Show> shows;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Show> getShows() {
		return shows;
	}

	public void setShows(List<Show> shows) {
		this.shows = shows;
	}
    
    
}
