package com.bookmyshow.theatreservice.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookmyshow.theatreservice.dto.ResponseStructure;
import com.bookmyshow.theatreservice.dto.createMovieDto;
import com.bookmyshow.theatreservice.entity.Movie;
import com.bookmyshow.theatreservice.exception.MovieNotFoundException;
import com.bookmyshow.theatreservice.repository.MovieRepository;
import com.bookmyshow.theatreservice.repository.ShowRepository;

@Service
public class MovieService {
	
	@Autowired
	private MovieRepository movierepository;
	
	@Autowired
	private ShowRepository showrepository;
	
//	=============== Create Movie  ===============	
	
	public ResponseEntity<ResponseStructure<Movie>> createMovie(createMovieDto moviedto) {
		
		Optional<Movie> optmovie =  movierepository.findByTitle(moviedto.getTitle());
		ResponseStructure<Movie> rs = new ResponseStructure<Movie>();
		if(optmovie.isPresent()) {
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("Movie Already Present");
			rs.setData(null);
			return new ResponseEntity<ResponseStructure<Movie>>(rs,HttpStatus.FOUND);
		}
		Movie newmovie = new Movie();
		newmovie.setTitle(moviedto.getTitle());
		newmovie.setDescription(moviedto.getDescription());
		newmovie.setCost(moviedto.getCost());
		newmovie.setDuration(moviedto.getDuration());
		newmovie.setLanguage(moviedto.getLanguage());
		newmovie.setShows(null);
		movierepository.save(newmovie);
		
		rs.setStatuscode(HttpStatus.CREATED.value());
		rs.setMessage("Movie Created Succssfully 👍");
		rs.setData(newmovie);
		
		return new ResponseEntity<ResponseStructure<Movie>>(rs,HttpStatus.CREATED);
	}
	
//	============== Fetch movie with Id ===============
	
	public Object findmoviewithid(long id) {
		Movie foundmovie = movierepository.findById(id).orElseThrow(() -> new MovieNotFoundException());
		ResponseStructure<Movie> rs = new ResponseStructure<Movie>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Movie Found");
		rs.setData(foundmovie);
		
		return new ResponseEntity<ResponseStructure<Movie>>(rs,HttpStatus.FOUND);
	}		
	public Object findmovie(String title) {
		Movie foundmovie = movierepository.findByTitle(title).orElseThrow(() -> new MovieNotFoundException());
		ResponseStructure<Movie> rs = new ResponseStructure<Movie>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Movie Found");
		rs.setData(foundmovie);
		
		return new ResponseEntity<ResponseStructure<Movie>>(rs,HttpStatus.FOUND);
	}
	
//	============= Delete Movie with Id ============
	
	public ResponseEntity<ResponseStructure<Movie>> deletemovie(long id) {
		Movie foundmovie = movierepository.findById(id).orElseThrow(() -> new MovieNotFoundException());
		ResponseStructure<Movie> rs = new ResponseStructure<Movie>();
		movierepository.delete(foundmovie);
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Movie Deleted Successfully.");
		rs.setData(null);
		
		return new ResponseEntity<ResponseStructure<Movie>>(rs,HttpStatus.FOUND);
	}
	public ResponseEntity<ResponseStructure<Movie>> deletemovie(String title) {
		Movie foundmovie = movierepository.findByTitle(title).orElseThrow(() -> new MovieNotFoundException());
		ResponseStructure<Movie> rs = new ResponseStructure<Movie>();
		movierepository.delete(foundmovie);
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Movie Deleted Successfully.");
		rs.setData(null);
		
		return new ResponseEntity<ResponseStructure<Movie>>(rs,HttpStatus.FOUND);
	}
	
//	=============== Fetch all available movies ===============	
	
	public List<Movie> allmovies() {
		List<Movie> movies = movierepository.findAll();
		ResponseStructure<Movie> rs = new ResponseStructure<Movie>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("All Movies Retrieved Successfully 👍");
		
		return movies;
	}
	
//	================ Fetch movie by Id ==================
	
		public Movie findmovieByTitle(String title) {
			Movie movie = movierepository.findByTitleEqualsIgnoreCase(title).orElseThrow(() -> new MovieNotFoundException());		
			return movie;
		}

		public List<Movie> upcomingMovies() {
		    return showrepository.findUpcomingMovies(LocalDate.now());
		}
}
