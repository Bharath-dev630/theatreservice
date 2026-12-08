package com.bookmyshow.theatreservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyshow.theatreservice.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long>{
	public Optional<Movie> findByTitle(String title);
	public Optional<Movie> findByTitleEqualsIgnoreCase(String title);
	public Optional<Movie> findByTitleIgnoreCase(String title);
}
