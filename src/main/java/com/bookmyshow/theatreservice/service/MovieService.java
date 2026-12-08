package com.bookmyshow.theatreservice.service;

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

@Service
public class MovieService {
	
	@Autowired
	private MovieRepository movierepository;
	
//	=============== Create Movie  ===============	
	
	public ResponseEntity<ResponseStructure<Movie>> createMovie(createMovieDto moviedto) {
		
		Optional<Movie> optmovie =  movierepository.findByTitle(moviedto.getTitle());
		ResponseStructure<Movie> rs = new ResponseStructure<Movie>();
		if(optmovie.isPresent()) {
			rs.setStatuscode(HttpStatus.CONFLICT.value());
			rs.setMessage("Movie Already Present");
			rs.setData(null);
			return new ResponseEntity<ResponseStructure<Movie>>(rs,HttpStatus.CONFLICT);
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
	
	 // =============== Find Movie With ID ===============

    public ResponseEntity<ResponseStructure<Movie>> findmoviewithid(long id) {

        Movie foundmovie = movierepository.findById(id).orElseThrow(() -> new MovieNotFoundException());

        ResponseStructure<Movie> rs = new ResponseStructure<>();

        rs.setStatuscode(HttpStatus.OK.value());
        rs.setMessage("Movie Found");
        rs.setData(foundmovie);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }	
	
	// =============== Find Movie By Title ===============

    public ResponseEntity<ResponseStructure<Movie>> findmovie(String title) {

        Movie foundmovie = movierepository.findByTitleIgnoreCase(title).orElseThrow(() -> new MovieNotFoundException());

        ResponseStructure<Movie> rs = new ResponseStructure<>();

        rs.setStatuscode(HttpStatus.OK.value());
        rs.setMessage("Movie Found");
        rs.setData(foundmovie);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }
	
	// =============== Delete Movie By ID ===============

    public ResponseEntity<ResponseStructure<Movie>> deletemovie(long id) {

        Movie foundmovie = movierepository.findById(id).orElseThrow(() -> new MovieNotFoundException());

        if (foundmovie.getShows() != null && !foundmovie.getShows().isEmpty()) {

            throw new RuntimeException("Cannot delete movie because shows are available");
        }

        movierepository.delete(foundmovie);

        ResponseStructure<Movie> rs = new ResponseStructure<>();

        rs.setStatuscode(HttpStatus.OK.value());
        rs.setMessage("Movie Deleted Successfully");
        rs.setData(null);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }
	
	// =============== Delete Movie By Title ===============

    public ResponseEntity<ResponseStructure<Movie>> deletemovie(String title) {

        Movie foundmovie = movierepository.findByTitleIgnoreCase(title).orElseThrow(() -> new MovieNotFoundException());

        if (foundmovie.getShows() != null &&!foundmovie.getShows().isEmpty()) {

            throw new RuntimeException("Cannot delete movie because shows are available");
        }

        movierepository.delete(foundmovie);

        ResponseStructure<Movie> rs = new ResponseStructure<>();

        rs.setStatuscode(HttpStatus.OK.value());
        rs.setMessage("Movie Deleted Successfully");
        rs.setData(null);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }
	
	 // =============== Fetch All Movies ===============

    public ResponseEntity<ResponseStructure<List<Movie>>> allmovies() {

        List<Movie> movies = movierepository.findAll();

        ResponseStructure<List<Movie>> rs = new ResponseStructure<>();

        rs.setStatuscode(HttpStatus.OK.value());
        rs.setMessage("All Movies Retrieved Successfully");
        rs.setData(movies);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }
}
