package com.bookmyshow.theatreservice.dto;

import com.bookmyshow.theatreservice.entity.Address;

import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateTheatreDto {
	
	@NotBlank(message = "Theatre name is required")
	private String name;
	
	@NotBlank(message = "Theatre description is required")
    private String description;
	
	@NotBlank(message = "City is required")
    private String city;
    
	@Min(value = 6000000000L, message = "Phone number must start with 6, 7, 8, or 9")
    @Max(value = 9999999999L, message = "Phone number must contain exactly 10 digits")
    private long contactnumber;
	
	@Email(message = "Enter a valid email address")
    private String email;
	
	@NotNull(message = "Total screens is required")
	@Positive(message = "Total screens must be greater than zero")
    private int totalscreens;
   
	@NotNull(message = "Address is required")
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
