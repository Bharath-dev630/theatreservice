package com.bookmyshow.theatreservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateMovieDto {
	
	@NotBlank(message = "Movie title is required")
	private String title;
	
	@NotBlank(message = "Movie New title is required")
	private String newtitle;
	
	@NotBlank(message = "Movie description is required")
    private String description;
	
	@NotBlank(message = "Movie cost is required")
    private String cost;
	
	@NotNull(message = "Movie duration is required")
	@Positive(message = "Movie duration must be greater than zero")
    private double duration;
	
	@NotBlank(message = "Movie language is required")
    private String language;

	public UpdateMovieDto() {
		super();
	}

	public UpdateMovieDto(String title,String newtitle, String description, String cost, double duration, String language) {
		super();
		this.title = title;
		this.description = description;
		this.cost = cost;
		this.duration = duration;
		this.language = language;
		this.newtitle = newtitle;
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

	public String getCost() {
		return cost;
	}

	public void setCost(String cost) {
		this.cost = cost;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}
	public String getNewTitle() {
		return newtitle;
	}

	public void setNewTitle(String newtitle) {
		this.newtitle = newtitle;
	}
    
    
}
