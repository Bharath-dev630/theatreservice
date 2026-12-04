package com.bookmyshow.theatreservice.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.bookmyshow.theatreservice.dto.CreateTheatreDto;
import com.bookmyshow.theatreservice.dto.ResponseStructure;
import com.bookmyshow.theatreservice.dto.UpdateMovieDto;
import com.bookmyshow.theatreservice.dto.UpdateTheatreDto;
import com.bookmyshow.theatreservice.entity.Movie;
import com.bookmyshow.theatreservice.entity.Seats;
import com.bookmyshow.theatreservice.entity.Show;
import com.bookmyshow.theatreservice.entity.Theatre;
import com.bookmyshow.theatreservice.service.MovieService;
import com.bookmyshow.theatreservice.service.SeatsService;
import com.bookmyshow.theatreservice.service.TheatreService;

import jakarta.validation.Valid;

@RestController
public class TheatreController {
	
	@Autowired
	private TheatreService theatreservice;
	
	@Autowired
	private MovieService movieservice;
	
	@Autowired
	private SeatsService seatsservice;
	
	@PostMapping("/theatre/createAccount")
	public ResponseEntity<ResponseStructure<Theatre>> createTheatreAccount(@Valid @RequestBody CreateTheatreDto createtheatredto) {
		
		return theatreservice.createTheatreAccount(createtheatredto);
	}
	
	@GetMapping("/theatre/findTheatre")
	public Object findTheatre(@RequestParam long id) {
		
		return theatreservice.findTheatre(id);
	}
	
	@DeleteMapping("/theatre/deleteTheatre")
	public Object deleteTheatre(@RequestParam long id) {
		
		return theatreservice.deleteTheatre(id);
	}
	
	@GetMapping("/customer/buytickets")
	public List<Theatre> findtheatres(@RequestParam String movie,String language) {
		return theatreservice.findtheatres(movie,language);
	}	
	
	@GetMapping("Customer/seats")
	public void findSeats(@RequestParam long showid) {
		
	}
	
	@GetMapping("/allAvailableSeats")
	public ResponseStructure<List<Seats>> allAvailableSeats(@RequestParam long showId) {
		
		return theatreservice.allAvailableSeats(showId);
	}
	
	@PutMapping("/update/movie")
	public ResponseEntity<ResponseStructure<Movie>> updateMovie(@Valid @RequestBody UpdateMovieDto movie) {
		
		return theatreservice.updateMovie(movie);
	}
	
	@PatchMapping("/theatre/update")
	public ResponseEntity<ResponseStructure<Theatre>> updateTheatre(@Valid @RequestBody UpdateTheatreDto theatredto) {
		
		return theatreservice.updateTheatre(theatredto);
	}
	
	@DeleteMapping("/theatre/show/delete")
	public ResponseEntity<ResponseStructure<Show>> deleteShow(@RequestParam long theatreId,@RequestParam long showId) {
		
		return theatreservice.deleteshow(theatreId,showId);
	}
	
	@GetMapping("/theatre/find/shows")
	public List<Show> findShows(@RequestParam String date) {
		return theatreservice.findShows(date);
	}
	
	@GetMapping("/theatre/All/bookedSeats")
	public ResponseStructure<List<Seats>> bookedSeats(@RequestParam long showId) {
		
		return theatreservice.getBookedSeats(showId);
	}
	
	@GetMapping("/theatre/seatsStatus")
	public ResponseStructure<List<Seats>> seatsStatus(@RequestParam long showId) {
		
		return theatreservice.getSeatsWithStatus(showId);
	}
	
//	@GetMapping("/theatre/upcomingMovies")
//	public List<Movie> upcomingMovies() {
//		
//		return movieservice.upcomingMovies();
//	}
	
	@GetMapping("/theatre/bookingStatus")
	public Object bookingStatus(@RequestParam long showId,@RequestParam String seatNumber) {

	    return seatsservice.bookingStatus(showId, seatNumber);
	}
}
