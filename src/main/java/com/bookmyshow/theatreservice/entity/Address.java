package com.bookmyshow.theatreservice.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String country;

    private String state;

    private String city;

    // One Address belongs to One Theatre
    @OneToOne(cascade = CascadeType.ALL)
    private Theatre theatre;

    // Default Constructor
    public Address() {
    	
    }

    public Address(String country, String state, String city, Theatre theatre) {
		super();
		this.country = country;
		this.state = state;
		this.city = city;
		this.theatre = theatre;
	}


    // Getter and Setter methods

	public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public void setTheatre(Theatre theatre) {
        this.theatre = theatre;
    }
}
