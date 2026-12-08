package com.bookmyshow.theatreservice.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookmyshow.theatreservice.entity.Movie;
import com.bookmyshow.theatreservice.entity.Show;


@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
	
	public boolean existsByDateAndTimeAndScreennumber(LocalDate localDate, LocalTime localTime, int screennumber);

	public List<Show> findByTitleIgnoreCaseAndLanguagesIgnoreCase(String movie, String language);

	public Optional<Show> findById(int showId);

	boolean existsByDateAndTimeAndScreennumberAndIdNot(LocalDate date,LocalTime time,int screennumber,long id);

	public List<Show> findByDate(String date);

	public boolean existsByDateAndTimeAndScreennumberAndTheatre_IdAndIdNot(LocalDate date, LocalTime time,
			int screennumber, long theatreId, long showId);
	
}
