package com.bookmyshow.theatreservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateShowDto {
	
	@NotNull(message = "Movie ID is required")
	@Positive(message = "Movie ID must be positive")
    private long movieid;
	
	@NotBlank(message = "Movie title is required")
    private String title;
	
	@NotBlank(message = "Movie description is required")
    private String description;
	
    @NotNull(message = "Show date is required")
	@FutureOrPresent(message = "Show date cannot be in the past")
    private LocalDate date;
    
    @NotNull(message = "Show time is required")
    private LocalTime time;
    
    @NotNull(message = "Movie duration is required")
    @Positive(message = "Duration must be greater than zero")
    private double duration;
    
    @NotBlank(message = "Movie language is required")
    private String languages;
    
    @NotNull(message = "Screen number is required")
    @Positive(message = "Screen number must be positive")
    private int screennumber;
    
    @NotNull(message = "Seat capacity is required")
    @Positive(message = "Seat capacity must be greater than zero")
    private int capacityseats;

    // No-argument constructor
    public CreateShowDto() {
    	
    }

    // Parameterized constructor
    public CreateShowDto(long movieid, String title,String description, LocalDate date, LocalTime time,
                double duration, String languages, int screennumber,int capacityseats) {

        this.movieid = movieid;
        this.title = title;
        this.description = description;
        this.date = date;
        this.time = time;
        this.duration = duration;
        this.languages = languages;
        this.screennumber = screennumber;
        this.capacityseats = capacityseats;
    }

    // Getters and Setters

    public long getMovieId() {
        return movieid;
    }

    public void setMovie(long movieid) {
        this.movieid = movieid;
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
    
    public int getCapacityseats() {
    	return capacityseats;
    }
    
    public void setCapacityseats(int capacityseats) {
    	this.capacityseats = capacityseats;
    }
}
