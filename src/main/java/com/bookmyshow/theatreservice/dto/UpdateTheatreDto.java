package com.bookmyshow.theatreservice.dto;

import java.util.List;

import com.bookmyshow.theatreservice.entity.Show;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateTheatreDto {
	
	private long id;
	
	@NotBlank(message = "Theatre name is required")
	private String name;
	
	@NotBlank(message = "Theatre description is required")
    private String description;
	
	@NotBlank(message = "City is required")
    private String city;
    
	@Min(value = 6000000000L, message = "Customer number must start with 6, 7, 8, or 9")
	@Max(value = 9999999999L, message = "Customer number must contain exactly 10 digits")
    private long contactnumber;
	
	@Email(message = "Enter a valid email address")
    private String email;
	
	@NotNull(message = "Total screens is required")
	@Positive(message = "Total screens must be greater than zero")
    private int totalscreens;
	
	@NotBlank(message = "Theatre status is required")
    private String status;
   
	@NotBlank(message = "Address is required")
    private String address;
    
	@NotNull(message = "Show details are required")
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
