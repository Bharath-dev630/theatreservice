package com.bookmyshow.theatreservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookmyshow.theatreservice.entity.Movie;

@Repository
public interface AdminRepository extends JpaRepository<Movie, Long>{
	public Optional<Movie> findByTitle(String title);
}
