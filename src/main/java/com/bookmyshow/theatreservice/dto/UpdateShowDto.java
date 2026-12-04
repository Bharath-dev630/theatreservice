package com.bookmyshow.theatreservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateShowDto {
	
	@NotNull(message = "Show ID is required")
	@Positive(message = "Show ID must be positive")
	private long id;
	
	@NotNull(message = "Show date is required")
	@FutureOrPresent(message = "Show date cannot be in the past")
	private LocalDate date;
    
	@NotNull(message = "Show time is required")
    private LocalTime time;
    
	@NotNull(message = "Screen number is required")
    @Positive(message = "Screen number must be positive")
    private int screennumber;

	public UpdateShowDto() {
		super();
	}

	public UpdateShowDto(long id, LocalDate date, LocalTime time, int screennumber) {
		super();
		this.id = id;
		this.date = date;
		this.time = time;
		this.screennumber = screennumber;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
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

	public int getScreennumber() {
		return screennumber;
	}

	public void setScreennumber(int screennumber) {
		this.screennumber = screennumber;
	}
    
    
}
