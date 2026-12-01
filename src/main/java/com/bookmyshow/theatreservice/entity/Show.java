package com.bookmyshow.theatreservice.entity;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "shows")
public class Show {

	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    // Many Shows can belong to One Movie
    
    @ManyToOne
    private Movie movie;

    private String title;

    private String description;
    
//    @Column(columnDefinition = "DATE")
    private LocalDate date;
    
//    @Column(columnDefinition = "TIME")
    private LocalTime time;
    
    private double duration;

    private String languages;

    private int screennumber;
    
    private int capacityofseats;
    
    @OneToMany(mappedBy = "show",cascade = CascadeType.ALL)
    private List<Seats> seats;
    
    // Many Shows can belong to One Theatre
    @ManyToOne(cascade = CascadeType.ALL)
    private Theatre theatre;

    // Default Constructor
    public Show() {
    
    }
    
    public Show(Movie movie, String title, String description, LocalDate date, LocalTime time, double duration, String languages, int screennumber,
			Theatre theatre, List<Seats> seats) {
		super();
		this.movie = movie;
		this.title = title;
		this.description = description;
		this.date = date;
		this.time = time;
		this.duration = duration;
		this.languages = languages;
		this.screennumber = screennumber;
		this.theatre = theatre;
		this.seats = seats;
	}
    
    // Getters and Setters
    
	public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public String getLanguages() {
        return languages;
    }

    public void setLanguages(String languages) {
        this.languages = languages;
    }

    public int getScreennumber() {
        return screennumber;
    }

    public void setScreennumber(int screennumber) {
        this.screennumber = screennumber;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public void setTheatre(Theatre theatre) {
        this.theatre = theatre;
    }

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getTime() {
		return time;
	}

	public void setTime(LocalTime time) {
		this.time = time;
	}

	public int getCapacityofseats() {
		return capacityofseats;
	}

	public void setCapacityofseats(int capacityofseats) {
		this.capacityofseats = capacityofseats;
	}

	public List<Seats> getSeats() {
		return seats;
	}

	public void setSeats(List<Seats> seats) {
		this.seats = seats;
	}
	
	
    
}
