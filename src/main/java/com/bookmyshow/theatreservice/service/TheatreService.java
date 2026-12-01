package com.bookmyshow.theatreservice.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookmyshow.theatreservice.dto.CreateTheatreDto;
import com.bookmyshow.theatreservice.dto.ResponseStructure;
import com.bookmyshow.theatreservice.dto.UpdateMovieDto;
import com.bookmyshow.theatreservice.dto.UpdateTheatreDto;
import com.bookmyshow.theatreservice.entity.Movie;
import com.bookmyshow.theatreservice.entity.Seats;
import com.bookmyshow.theatreservice.entity.Show;
import com.bookmyshow.theatreservice.entity.Theatre;
import com.bookmyshow.theatreservice.exception.MovieNotFoundException;
import com.bookmyshow.theatreservice.exception.ShowNotFoundException;
import com.bookmyshow.theatreservice.exception.TheatreAlreadyExistWithContactException;
import com.bookmyshow.theatreservice.exception.TheatreNotFoundException;
import com.bookmyshow.theatreservice.exception.TheatreNotFoundWithIdException;
import com.bookmyshow.theatreservice.repository.MovieRepository;
import com.bookmyshow.theatreservice.repository.ShowRepository;
import com.bookmyshow.theatreservice.repository.TheatreRepository;

import jakarta.transaction.Transactional;


@Service
public class TheatreService {
	@Autowired
	private TheatreRepository theatrerepository;
	
	@Autowired
	private ShowRepository showrepository;
	
	@Autowired
	private MovieRepository movierepository;
	
	
// 		============== Theatre Save Operation  ================		
	
	public ResponseEntity<ResponseStructure<Theatre>> createTheatreAccount(CreateTheatreDto createtheatredto) {
		
		Optional<Theatre> theatreoptional = theatrerepository.findByContactnumber(createtheatredto.getContactnumber());
		if(theatreoptional.isPresent()) {
			throw new TheatreAlreadyExistWithContactException();
		}
		Theatre newtheatre = new Theatre();
		newtheatre.setName(createtheatredto.getName());
		newtheatre.setEmail(createtheatredto.getEmail());
		newtheatre.setCity(createtheatredto.getCity());
		newtheatre.setContactnumber(createtheatredto.getContactnumber());
		newtheatre.setAddress(createtheatredto.getAddress());
		newtheatre.setDescription(createtheatredto.getDescription());
		newtheatre.setTotalscreens(createtheatredto.getTotalscreens());
		newtheatre.setStatus("Closed");
		
		Theatre savedTheatre = theatrerepository.save(newtheatre);
		ResponseStructure<Theatre> responseStructure = new ResponseStructure<Theatre>();
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		responseStructure.setMessage("New Theatre Created Successfully 👍");
		responseStructure.setData(savedTheatre);
		return new ResponseEntity<ResponseStructure<Theatre>>(responseStructure,HttpStatus.CREATED);
	}

//		==============  Theatre Find Operation  ================
	
		public Object findTheatre(long id) {
			Theatre theatre = theatrerepository.findById(id).orElseThrow(() -> new TheatreNotFoundWithIdException());
			ResponseStructure<Theatre> rs = new ResponseStructure<Theatre>();
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("Theatre Found");
			rs.setData(theatre);
			
			return new ResponseEntity<ResponseStructure<Theatre>>(rs,HttpStatus.FOUND);
		}
		
//		============== Theatre Delete Operation ===============
		
		public ResponseEntity<ResponseStructure<Theatre>> deleteTheatre(long id) {
			Theatre theatre = theatrerepository.findById(id).orElseThrow(() -> new TheatreNotFoundException());
			ResponseStructure<Theatre> rs = new ResponseStructure<Theatre>();
			theatrerepository.delete(theatre);
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("Theatre Deleted Successfully.");
			rs.setData(null);
			
			return new ResponseEntity<ResponseStructure<Theatre>>(rs,HttpStatus.FOUND);
		}
		
// ---------------		
		public List<Theatre> findtheatres(String movie, String language) {

		    List<Show> shows = showrepository.findByTitleIgnoreCaseAndLanguagesIgnoreCase(movie, language);

		    if (shows.isEmpty()) {
		        throw new MovieNotFoundException();
		    }

		    List<Theatre> theatres = new ArrayList<>();

		    for (Show show : shows) {

		        Theatre theatre = show.getTheatre();

		        boolean exists = false;

		        for (Theatre t : theatres) {

		            if (t.getId() == theatre.getId()) {
		                exists = true;
		                break;
		            }
		        }

		        if (!exists) {
		            theatres.add(theatre);
		        }
		    }

		    return theatres;
		}
		
//	============== Find All Available Seats ==================
		
		public ResponseStructure<List<Seats>>  allAvailableSeats(long id) {
			
			Show show = showrepository.findById(id).orElseThrow(() -> new ShowNotFoundException());
			List<Seats> seats = show.getSeats();
			
			ResponseStructure<List<Seats>> rs = new ResponseStructure<>();
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("Show Found");
			rs.setData(seats);
			return rs;
		}

		public ResponseEntity<ResponseStructure<Movie>> updateMovie(UpdateMovieDto movie) {
			
			Movie updateMovie = movierepository.findByTitle(movie.getTitle()).orElseThrow(() -> new MovieNotFoundException());
			
			updateMovie.setTitle(movie.getNewTitle());
			updateMovie.setLanguage(movie.getLanguage());
			updateMovie.setDuration(movie.getDuration());
			updateMovie.setCost(movie.getCost());
			updateMovie.setDescription(movie.getDescription());
			
			ResponseStructure<Movie> rs = new ResponseStructure<Movie>();
			rs.setStatuscode(HttpStatus.ACCEPTED.value());
			rs.setMessage("Movie Updated Successfully..");
			rs.setData(updateMovie);
			movierepository.save(updateMovie);
			
			return new ResponseEntity<ResponseStructure<Movie>>(rs,HttpStatus.ACCEPTED);
		}

		public ResponseEntity<ResponseStructure<Theatre>> updateTheatre(UpdateTheatreDto theatredto) {
			Theatre newtheatre = theatrerepository.findById(theatredto.getId()).orElseThrow();
			newtheatre.setName(theatredto.getName());
			newtheatre.setCity(theatredto.getCity());
			newtheatre.setStatus(theatredto.getStatus());
			newtheatre.setTotalscreens(theatredto.getTotalscreens());
			
			theatrerepository.save(newtheatre);
			ResponseStructure<Theatre> rs = new ResponseStructure<Theatre>();
			rs.setStatuscode(HttpStatus.ACCEPTED.value());
			rs.setMessage("Theatre Updated Successfully..");
			rs.setData(newtheatre);
			return new ResponseEntity<ResponseStructure<Theatre>>(rs,HttpStatus.ACCEPTED);
		}
		
		
		public ResponseEntity<ResponseStructure<Show>> deleteshow(long theatreId, long showId) {

		    Theatre theatre = theatrerepository.findById(theatreId).orElseThrow(() -> new TheatreNotFoundException());

		    Show show = showrepository.findById(showId).orElseThrow(() -> new ShowNotFoundException());

		    // Verify that this show belongs to the given theatre
		    if (!theatre.getShows().contains(show)) {
		        throw new RuntimeException("Show does not belong to this theatre");
		    }

		    // Remove the show from the theatre
		    theatre.getShows().remove(show);

		    // Delete the show from the database
		    showrepository.delete(show);

		    ResponseStructure<Show> rs = new ResponseStructure<>();

		    rs.setStatuscode(HttpStatus.OK.value());
		    rs.setMessage("Show Deleted Successfully");
		    rs.setData(show);

		    return new ResponseEntity<>(rs, HttpStatus.OK);
		}

		// Find All shows by date
		public List<Show> findShows(String date) {
			List<Show> shows =  showrepository.findByDate(date);
			List<Show> result = new ArrayList();
			for(Show show:shows) {
				result.add(show);
			}
			return result;
		}

		// Find all Booked seats
		public ResponseStructure<List<Seats>> getBookedSeats(long showId) {
			Show show = showrepository.findById(showId).orElseThrow(() -> new ShowNotFoundException());
			List<Seats> seats = show.getSeats();
			List<Seats> booked = new ArrayList();
			for(Seats seat: seats) {
				if(seat.getStatus().equals("BOOKED")) {
					booked.add(seat);
				}
			}
			ResponseStructure<List<Seats>> bookedSeats = new ResponseStructure<List<Seats>>();
			bookedSeats.setStatuscode(HttpStatus.FOUND.value());
			bookedSeats.setMessage("Found Booked seats..");
			bookedSeats.setData(booked);
			return bookedSeats;
		}

		// Find Seats With Status
		public ResponseStructure<List<Seats>> getSeatsWithStatus(long showId) {
			Show show = showrepository.findById(showId).orElseThrow(() -> new ShowNotFoundException());
			List<Seats> seatsStatus = show.getSeats();
			
			ResponseStructure<List<Seats>> rs = new ResponseStructure<List<Seats>>();
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("All avialable seats with status..");
			rs.setData(seatsStatus);
			return rs;
		}
		
		
		
		
		
//	=============== Booking Seat ====================
		
//		@Transactional
//	    public SeatLockResponse lockSeats(SeatBookingDto request) {
//
//	        int showId = request.getShowId();
//
//	        List<String> seatNumbers =request.getSeatNumbers().stream().distinct().toList();
//
//	        if (seatNumbers.isEmpty()) {
//	            throw new RuntimeException("Please select at least one seat");
//	        }
//
//	        // Find and lock all selected seat records
//	        List<Seats> seats = seatrepository.findSeatsForUpdate(showId, seatNumbers);
//
//	        if (seats.size() != seatNumbers.size()) {
//	            throw new RuntimeException(
//	                    "Some selected seats are not available");
//	        }
//
//	        LocalDateTime now = LocalDateTime.now();
//
//	        // Check all seats before updating any
//	        for (Seats seat : seats) {
//
//	            if ("BOOKED".equalsIgnoreCase(seat.getStatus())) {
//
//	                throw new RuntimeException(seat.getSeatno() + " is already booked");
//	            }
//
//	            if ("LOCKED".equalsIgnoreCase(seat.getStatus())&& seat.getLockedUntil() != null
//	                    && seat.getLockedUntil().isAfter(now)) {
//
//	                throw new RuntimeException(seat.getSeatno() + " is temporarily locked");
//	            }
//
//	            if ("LOCKED".equalsIgnoreCase(seat.getStatus())&& seat.getLockedUntil() == null) {
//
//	                throw new RuntimeException(seat.getSeatno() + " is unavailable");
//	            }
//	        }
//
//	        // Generate unique booking ID
//	        String bookingId = UUID.randomUUID().toString();
//
//	        // Freeze for 5 minutes
//	        LocalDateTime expiry = now.plusMinutes(5);
//
//	        for (Seats seat : seats) {
//
//	            seat.setStatus("LOCKED");
//	            seat.setBookingId(bookingId);
//	            seat.setLockedUntil(expiry);
//	        }
//
//	        seatrepository.saveAll(seats);
//
//	        return new SeatLockResponse(bookingId,"Seats locked successfully",expiry);
//		}
}



//	=============== Theatre Update Operation  ===============