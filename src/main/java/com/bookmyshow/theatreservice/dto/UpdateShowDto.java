package com.bookmyshow.theatreservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class UpdateShowDto {
	
	private long id;
	
	private LocalDate date;
    
    private LocalTime time;
    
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
