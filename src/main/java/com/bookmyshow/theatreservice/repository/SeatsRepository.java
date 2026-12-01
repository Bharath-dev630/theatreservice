package com.bookmyshow.theatreservice.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyshow.theatreservice.entity.Seats;

public interface SeatsRepository extends JpaRepository<Seats, Long> {

	List<Seats> findByShow_IdAndSeatnoInOrderByIdAsc(int showId, List<String> seatNumbers);

//	List<Seats> findByBookingIdForUpdate(String bookingId);

//	List<Seats> findByBookingIdOrderByIdAsc(String bookingId);

	List<Seats> findByStatusAndLockedUntilLessThanEqual(String string, LocalDateTime now);

	List<Seats> findByShowId(long showId);

	List<Seats> findByShow_IdAndSeatnoIn(long showId, List<String> seatNumbers);

}
