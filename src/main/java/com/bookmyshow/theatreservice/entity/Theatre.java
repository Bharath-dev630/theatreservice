package com.bookmyshow.theatreservice.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "theatre")
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String name;

    private String description;

    private String city;
    
    @Column(unique = true)
    private long contactnumber;

    private String email;

    private int totalscreens;

    private String status;

    // One Theatre has One Address
    @OneToOne(cascade = CascadeType.ALL)
    private Address address;

    // One Theatre has Multiple Shows
    @OneToMany
    @JsonIgnore
    private List<Show> shows;

    // Default Constructor
    public Theatre() {
    	
    }   

    // Getters and Setters

    public Theatre(String name, String description, String city, long contactnumber, String email, int totalscreens,
			String status, Address address, List<Show> shows) {
		super();
		this.name = name;
		this.description = description;
		this.city = city;
		this.contactnumber = contactnumber;
		this.email = email;
		this.totalscreens = totalscreens;
		this.status = status;
		this.address = address;
		this.shows = shows;
	}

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

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Show> getShows() {
        return shows;
    }

    public void setShows(List<Show> shows) {
        this.shows = shows;
    }
}