package com.bookmyshow.theatreservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;

//import com.bookmyshow.theatreservice.entity.Movie;

//import jakarta.persistence.*;

public class CreateShowDto {

    private long movieid;
    private String title;
    private String description;
    private LocalDate date;
    private LocalTime time;
    private double duration;
    private String languages;
    private int screennumber;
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
