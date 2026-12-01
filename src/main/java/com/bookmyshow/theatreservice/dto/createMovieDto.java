package com.bookmyshow.theatreservice.dto;

public class createMovieDto {
	
	 	private String title;

	    private String description;

	    private String cost;

	    private double duration;

	    private String language;

		public createMovieDto() {
			super();
		}

		public createMovieDto(String title, String description, String cost, double duration, String language) {
			super();
			this.title = title;
			this.description = description;
			this.cost = cost;
			this.duration = duration;
			this.language = language;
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
	    
	    
}
