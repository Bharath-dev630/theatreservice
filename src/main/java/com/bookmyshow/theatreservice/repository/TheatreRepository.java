package com.bookmyshow.theatreservice.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookmyshow.theatreservice.entity.Show;
import com.bookmyshow.theatreservice.entity.Theatre;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, Long> {
	public Optional<Theatre> findByContactnumber(long contact);

//	public void deleteshow(Show show);
	
//	public Optional<Show> findByTitle(String title);
//	public Optional<Show> findByDate(String date);
//	public Optional<Show> findByTime(String time);
	
}
