package com.bookmyshow.theatreservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyshow.theatreservice.dto.BookingConfirmationResponseDto;
import com.bookmyshow.theatreservice.dto.PaymentConfirmDto;
import com.bookmyshow.theatreservice.dto.SeatBookingRequestDto;
import com.bookmyshow.theatreservice.dto.SeatLockResponse;
import com.bookmyshow.theatreservice.entity.Seats;
import com.bookmyshow.theatreservice.service.SeatsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/theatre/seats")
public class SeatsController {

    @Autowired
    private SeatsService seatsService;

    // Display seats for a particular show
    @GetMapping("/show")
    public ResponseEntity<List<Seats>> getSeats(@RequestParam long showId) {
    	
    	return ResponseEntity.ok(seatsService.getSeatsByShow(showId));
    }
    
    // Freeze multiple seats
    @PostMapping("/lock")
    public ResponseEntity<SeatLockResponse> lockSeats(@Valid @RequestBody SeatBookingRequestDto request) {

        return ResponseEntity.ok(seatsService.lockSeats(request));
    }

    @PostMapping("payment/confirm")
    public ResponseEntity<BookingConfirmationResponseDto> confirmBooking(@Valid @RequestBody PaymentConfirmDto request) {

        return ResponseEntity.ok(seatsService.confirmBooking(request));
    }
    
    

}
