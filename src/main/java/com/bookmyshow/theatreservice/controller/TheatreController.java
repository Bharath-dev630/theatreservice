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
import com.bookmyshow.theatreservice.service.TheatreService;

@RestController
public class TheatreController {
	
	@Autowired
	private TheatreService theatreservice;
	
	@PostMapping("/theatre/createAccount")
	public ResponseEntity<ResponseStructure<Theatre>> createTheatreAccount(@RequestBody CreateTheatreDto createtheatredto) {
		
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
	public ResponseEntity<ResponseStructure<Movie>> updateMovie(@RequestBody UpdateMovieDto movie) {
		
		return theatreservice.updateMovie(movie);
	}
	
	@PatchMapping("/theatre/update")
	public ResponseEntity<ResponseStructure<Theatre>> updateTheatre(@RequestBody UpdateTheatreDto theatredto) {
		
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
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	@GetMapping("/bookseat")
//	public Object bookSeat(@RequestParam long showId,@RequestParam String seatno) {
//		
//		return theatreservice.bookseat(showId,seatno);
//	}
	
//	@PostMapping("/admin/createMovie")
//	public Object createMovie(@RequestBody createMovieDto moviedto) {
//			
//		return movieservice.createMovie(moviedto);
//	}
//	
//	
//	@GetMapping("/admin/movie/findmoviewithid")
//	public Object findmovieid(@RequestParam long id) {
//		
//		return movieservice.findmoviewithid(id);
//	}
//	
//	@GetMapping("admin/movie/findmovie")
//	public Object findmovie(@RequestParam String title) {
//		
//		return movieservice.findmovie(title);
//	}
//	
//	@DeleteMapping("admin/movie/deletemoviewithid")
//	public Object deletemovie(@RequestParam long id) {
//		
//		return movieservice.deletemovie(id);
//	}
//	@DeleteMapping("admin/movie/deletemovie")
//	public Object deletemovie(@RequestParam String title) {
//		
//		return movieservice.deletemovie(title);
//	}
	
//	@GetMapping("admin/movie/allmovies")
//	public List<Movie> allmovies() {
//		
//		return movieservice.allmovies();
//	}
//	
//	@PostMapping("/admin/theatre/createNewShow")
//	public Object createshow(@RequestBody CreateShowDto showdto,@RequestParam long theatreid) {
//		
//		return showservice.createshow(showdto,theatreid);
//	}
	
//	@GetMapping("/theatre/findAllPlayingShows")
//	public List<Show> findAllPlayingShows(@RequestParam long theatreid) {
//		return showservice.findAllPlayingShows(theatreid);
//	}
//	
//	@GetMapping("/theatre/findShow")
//	public Object findShow(@RequestParam long id) {
//		return showservice.findShow(id);
//	}
//	
//	@PatchMapping("/theatre/updateShow")
//	public ResponseEntity<ResponseStructure<Show>> updateShow(@RequestBody UpdateShowDto updateshowdto) {
//		
//		return showservice.updateShow(updateshowdto);
//	}
//	
//	@GetMapping("/customer/findmovie")
//	public Object findmovieByTitle(@RequestParam String title) {
//		return theatreservice.findmovie(title);
//	}
	

	
	
	
}
