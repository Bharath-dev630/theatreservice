package com.bookmyshow.theatreservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyshow.theatreservice.dto.CreateShowDto;
import com.bookmyshow.theatreservice.dto.ResponseStructure;
import com.bookmyshow.theatreservice.dto.UpdateShowDto;
import com.bookmyshow.theatreservice.dto.createMovieDto;
import com.bookmyshow.theatreservice.entity.Movie;
import com.bookmyshow.theatreservice.entity.Show;
import com.bookmyshow.theatreservice.service.MovieService;
import com.bookmyshow.theatreservice.service.ShowService;

@RestController
//@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private MovieService movieservice;
	
	@Autowired
	private ShowService showservice;
	
	@PostMapping("/admin/createMovie")
	public Object createMovie(@RequestBody createMovieDto moviedto) {
			
		return movieservice.createMovie(moviedto);
	}
	
	@GetMapping("/admin/movie/findmoviewithid")
	public Object findmovieid(@RequestParam long id) {
		
		return movieservice.findmoviewithid(id);
	}
	
	@GetMapping("/admin/movie/findmovie")
	public Object findmovie(@RequestParam String title) {
		
		return movieservice.findmovie(title);
	}
	
	@DeleteMapping("/admin/movie/deletemoviewithid")
	public Object deletemovie(@RequestParam long id) {
		
		return movieservice.deletemovie(id);
	}
	@DeleteMapping("/admin/movie/deletemovie")
	public Object deletemovie(@RequestParam String title) {
		
		return movieservice.deletemovie(title);
	}
	
	@GetMapping("/admin/movie/allmovies")
	public List<Movie> allmovies() {
		
		return movieservice.allmovies();
	}
	
	@PostMapping("/admin/theatre/createNewShow")
	public Object createshow(@RequestBody CreateShowDto showdto,@RequestParam long theatreid) {
		
		return showservice.createshow(showdto,theatreid);
	}
	@GetMapping("/theatre/findAllPlayingShows")
	public List<Show> findAllPlayingShows(@RequestParam long theatreid) {
		
		return showservice.findAllPlayingShows(theatreid);
	}
	
	@GetMapping("/theatre/findShow")
	public Object findShow(@RequestParam long id) {
		
		return showservice.findShow(id);
	}
	
	@PatchMapping("/theatre/updateShow")
	public ResponseEntity<ResponseStructure<Show>> updateShow(@RequestBody UpdateShowDto updateshowdto) {
		
		return showservice.updateShow(updateshowdto);
	}
	
	
}
