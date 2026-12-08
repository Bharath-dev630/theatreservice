package com.bookmyshow.theatreservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookmyshow.theatreservice.dto.CreateShowDto;
import com.bookmyshow.theatreservice.dto.ResponseStructure;
import com.bookmyshow.theatreservice.dto.UpdateShowDto;
import com.bookmyshow.theatreservice.entity.Movie;
import com.bookmyshow.theatreservice.entity.Seats;
import com.bookmyshow.theatreservice.entity.Show;
import com.bookmyshow.theatreservice.entity.Theatre;
import com.bookmyshow.theatreservice.exception.MovieNotFoundException;
import com.bookmyshow.theatreservice.exception.ShowAlreadyExistsException;
import com.bookmyshow.theatreservice.exception.ShowNotFoundException;
import com.bookmyshow.theatreservice.exception.TheatreNotFoundException;
import com.bookmyshow.theatreservice.repository.MovieRepository;
import com.bookmyshow.theatreservice.repository.ShowRepository;
import com.bookmyshow.theatreservice.repository.TheatreRepository;

import jakarta.transaction.Transactional;

@Service
public class ShowService {
	
	@Autowired
	private TheatreRepository theatrerepository;
	
	@Autowired
	private MovieRepository movierepository;
	
	@Autowired
	private ShowRepository showrepository;
	
//	================ Create Show ==================
	
	public Object createshow(CreateShowDto show,long theatreid) {
		
		Theatre theatre = theatrerepository.findById(theatreid).orElseThrow(() -> new TheatreNotFoundException());
		boolean exist = showrepository.existsByDateAndTimeAndScreennumberAndIdNot(show.getDate(), show.getTime(), show.getScreennumber(), theatre.getId());
		if(exist) {
			throw new ShowAlreadyExistsException();
		}
		Show newshow = new Show();
		newshow.setTitle(show.getTitle());
		newshow.setDescription(show.getDescription());
		newshow.setDate(show.getDate());
		newshow.setTime(show.getTime());
		newshow.setDuration(show.getDuration());
		newshow.setScreennumber(show.getScreennumber());
		newshow.setLanguages(show.getLanguages());
		newshow.setCapacityofseats(show.getCapacityseats());
		
		Movie movie = movierepository.findById(show.getMovieId()).orElseThrow(() -> new MovieNotFoundException());
		newshow.setMovie(movie);
		newshow.setTheatre(theatre);
		
		
		//   Arranging Seats 
		
		 int totalSeats = show.getCapacityseats();
		    int seatsPerRow = 10;

		    char row = 'A';

		    List<Seats> seats = new ArrayList<>();

		    int totalRows = (int) Math.ceil((double) totalSeats / seatsPerRow);

		    for (int i = 1; i <= totalRows; i++) {

		        String category;
		        int price;
		        if (i <= 3) {
		            category = "SILVER";
		            price = 250;
		        }
		        else if (i <= 6) {
		            category = "GOLD";
		            price = 350;
		        }
		        else {
		            category = "PLATINUM";
		            price = 450;
		        }

		        for (int j = 1; j <= seatsPerRow && seats.size() < totalSeats; j++) {

		            int seatNumber = j;

		            Seats seat = new Seats();

		            seat.setSeatno(row + "" + seatNumber);
		            seat.setCategory(category);
		            seat.setStatus("AVAILABLE");
		            seat.setPrice(price);
		            
		         // Set relationship
		            seat.setShow(newshow);

		            seats.add(seat);
		        }

		        row++;
		    }
		    
		    // Assign seats to Show
		    newshow.setSeats(seats);

//		    seatsrepository.saveAll(seats);
		   // Save Show and automatically save Seats
		    showrepository.save(newshow);
		    
		// Update bidirectional relationships   
		theatre.getShows().add(newshow);
		movie.getShows().add(newshow);
		
		theatrerepository.save(theatre);
		movierepository.save(movie);
		
		ResponseStructure<Show> rs = new ResponseStructure<Show>();
		rs.setStatuscode(HttpStatus.CREATED.value());
		rs.setMessage("Show Created Successfully 👍");
		rs.setData(newshow);
		
		return new ResponseEntity<ResponseStructure<Show>>(rs,HttpStatus.CREATED);
	}
	
	
//	================= Find All Playing Shows ==================
	
	public List<Show> findAllShows(long theatreid) {

	    Theatre theatre = theatrerepository.findById(theatreid).orElseThrow(() -> new TheatreNotFoundException());

	    return theatre.getShows();
	}
	
//	================ Find Show with Show Id ===================		
	
	public ResponseEntity<ResponseStructure<Show>> findShow(long id) {

	    Show show = showrepository.findById(id).orElseThrow(() -> new ShowNotFoundException());
	    ResponseStructure<Show> rs = new ResponseStructure<>();
	    rs.setStatuscode(HttpStatus.OK.value());
	    rs.setMessage("Show Found Successfully");
	    rs.setData(show);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
//	================= Update Show ================
	
	@Transactional
	public ResponseEntity<ResponseStructure<Show>> updateShow(UpdateShowDto dto) {

	    Show show = showrepository.findById(dto.getId()).orElseThrow(() -> new ShowNotFoundException());

	    boolean exists = showrepository.existsByDateAndTimeAndScreennumberAndTheatre_IdAndIdNot(dto.getDate(),dto.getTime(),
	            dto.getScreennumber(),show.getTheatre().getId(),dto.getId());

	    if (exists) {
	        throw new ShowAlreadyExistsException();
	    }

	    if (show.getSeats().stream().anyMatch(seat -> "BOOKED".equals(seat.getStatus()))) {

	        throw new IllegalStateException("Cannot update a show with booked seats");
	    }

	    show.setDate(dto.getDate());
	    show.setTime(dto.getTime());
	    show.setScreennumber(dto.getScreennumber());

	    ResponseStructure<Show> rs = new ResponseStructure<>();

	    rs.setStatuscode(HttpStatus.OK.value());
	    rs.setMessage("Show Updated Successfully");
	    rs.setData(show);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
}

