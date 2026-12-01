package com.bookmyshow.theatreservice.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.client.RestTemplate;
import com.bookmyshow.theatreservice.dto.BookingConfirmationResponseDto;
import com.bookmyshow.theatreservice.dto.PaymentConfirmDto;
import com.bookmyshow.theatreservice.dto.RedisBookingDetails;
import com.bookmyshow.theatreservice.dto.SeatBookingRequestDto;
import com.bookmyshow.theatreservice.dto.SeatLockResponse;
import com.bookmyshow.theatreservice.entity.Seats;
import com.bookmyshow.theatreservice.entity.Show;
import com.bookmyshow.theatreservice.repository.SeatsRepository;
import com.bookmyshow.theatreservice.repository.ShowRepository;
import jakarta.transaction.Transactional;

@Service
public class SeatsService {

    @Autowired
    private SeatsRepository seatsRepository;
    
    @Autowired
    private ShowRepository showrepository;
    
    @Autowired
    private RedisService redisService;
    
    @Autowired
    private RestTemplate restTemplate;
    
//	============	==============
    
    public List<Seats> getSeatsByShow(long showId) {
    	
        return seatsRepository.findByShowId(showId);
    }
    
 //	================	===================
    
 // 1. Lock seats temporarily in Redis
    public SeatLockResponse lockSeats(SeatBookingRequestDto request) {

        long showId = request.getShowId();
        List<String> seatNumbers = request.getSeatNumbers().stream().distinct().toList();

        if (seatNumbers.isEmpty()) {
            throw new RuntimeException("Please select seats");
        }

        if (seatNumbers.size() != request.getSeatNumbers().size()) {
            throw new RuntimeException("Duplicate seat numbers are not allowed");
        }

        showrepository.findById(showId).orElseThrow(() -> new RuntimeException("Show not found"));
        List<Seats> seats = seatsRepository.findByShow_IdAndSeatnoIn(showId,seatNumbers);

        if (seats.size() != seatNumbers.size()) {
            throw new RuntimeException("One or more selected seats do not exist");
        }

        for (Seats seat : seats) {
            if ("BOOKED".equalsIgnoreCase(seat.getStatus())) {
                throw new RuntimeException("Seat " + seat.getSeatno() + " is already booked");
            }
        }

        List<String> lockedSeats = new ArrayList<>();

        try {
            for (String seatNumber : seatNumbers) {
                boolean locked = redisService.lockSeat(showId,seatNumber,request.getCustomerId());
                if (!locked) {
                    throw new RuntimeException("Seat " + seatNumber+ " is already selected by another customer");
                }

                lockedSeats.add(seatNumber);
            }

        } catch (RuntimeException exception) {

            redisService.releaseAllSeats(showId,lockedSeats,request.getCustomerId());
            throw exception;
        }

        	double totalPrice = 0.0;

        for (Seats seat : seats) {
            totalPrice += seat.getPrice();
        }
        RedisBookingDetails booking = new RedisBookingDetails();

        booking.setCustomerId(request.getCustomerId());
        booking.setShowId((int) showId);
        booking.setSeatNumbers(seatNumbers);
        booking.setCustomerName(request.getCustomerName());
        booking.setAmount(totalPrice);
        redisService.saveBookingDetails(request.getCustomerId(),booking);
        
        SeatLockResponse response = new SeatLockResponse();
        response.setCustomerId(request.getCustomerId());
        response.setShowId(showId);
        response.setSeatNumbers(seatNumbers);
        response.setTicketPrice(totalPrice);
        response.setMessage("Seats locked successfully");
        response.setExpiresAt(LocalDateTime.now().plusMinutes(2));

        return response;
    }
    
    
//	==================== Releasing All Expired Seats  From Locked to Available  ========================
    
    @Scheduled(fixedRate = 30000)
    @Transactional
    public void releaseExpiredSeats() {

        List<Seats> seats = seatsRepository.findByStatusAndLockedUntilLessThanEqual("LOCKED", LocalDateTime.now());

        for (Seats seat : seats) {

            seat.setStatus("AVAILABLE");
            seat.setCustomerId(null);
            seat.setLockedUntil(null);
        }

        seatsRepository.saveAll(seats);
    }
    



//==================	After payment is Done	====================   

		// 2. Confirm booking after successful payment
    @Transactional
    public BookingConfirmationResponseDto confirmBooking(PaymentConfirmDto request) {

        // 1. Call Payment Service
        boolean paymentSuccess = true;

        if (!paymentSuccess) {
            throw new RuntimeException("Payment failed");
        }

        // 2. Get booking details from Redis
        String customerId = request.getCustomerId();
        RedisBookingDetails booking = redisService.getBookingDetails(customerId);

        if (booking == null) {
            throw new RuntimeException("Booking not found or expired");
        }

        int showId = booking.getShowId();
        List<String> seatNumbers = booking.getSeatNumbers();
        int numberOfSeats = seatNumbers.size();

        // 3. Verify seat locks
        for (String seatNumber : seatNumbers) {

            if (!redisService.isSeatLockedByBooking(showId, seatNumber, customerId)) {
                throw new RuntimeException("Seat lock expired or invalid for " + seatNumber);
            }
        }

        // 4. Get show
        Show show = showrepository.findById(showId).orElseThrow(() -> new RuntimeException("Show not found"));

        // 5. Fetch seats
        List<Seats> seats = seatsRepository.findByShow_IdAndSeatnoIn(showId, seatNumbers);

        if (seats.size() != seatNumbers.size()) {
            throw new RuntimeException("Selected seats are not available");
        }

        double totalPrice = 0.0; 
        double convenienceFee = 30.0;

        // 6. Book seats
        for (Seats seat : seats) {

            if ("BOOKED".equalsIgnoreCase(seat.getStatus())) {
                throw new RuntimeException("Seat " + seat.getSeatno() + " is already booked");
            }

            seat.setStatus("BOOKED");
            totalPrice += seat.getPrice();
        }
        // Calculate convenience fee
        double totalConvenienceFee = seats.size() * convenienceFee;

        // Final amount
        double finalAmount = totalPrice + totalConvenienceFee;

        seatsRepository.saveAll(seats);

        // 7. Prepare Booking Confirmation
        BookingConfirmationResponseDto response = new BookingConfirmationResponseDto();
        Random random = new Random();
        int ticketId = 1000 + random.nextInt(9000);
        
        response.setTicketId(ticketId);
        response.setShowId(showId);
        response.setSeatNumbers(seatNumbers);
        response.setTicketPrice(totalPrice);
        response.setCustomerId(booking.getCustomerId());
        response.setCustomerName(booking.getCustomerName());
        response.setCustomerNumber(request.getCustomerNumber());
        response.setNumberOfSeats(numberOfSeats);
        response.setConvenienceFee(totalConvenienceFee);
        response.setTotalAmount(finalAmount);
        response.setMovieName(show.getMovie().getTitle());
        response.setShowDate(show.getDate());
        response.setShowTime(show.getTime());
        response.setLanguage(show.getLanguages());
        response.setScreenNumber(show.getScreennumber());
        response.setTheatreName(show.getTheatre().getName());
        response.setBookingDate(LocalDateTime.now());

        // 8. Release locks after DB commit
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                        redisService.releaseAllSeats(showId, seatNumbers, customerId);
                    }
                }
        );

        return response;
    }
    
//    public boolean processPayment() {
//    	String url = "http://localhost:8082/pay/confirm";
//    	 return restTemplate.getForObject(url, Boolean.class);
//    }
 
//===================	Release seats ======================

// 3. Release seats if payment fails
		public void releaseSeats(SeatBookingRequestDto request) {
		
		redisService.releaseAllSeats(request.getShowId(),request.getSeatNumbers(),request.getCustomerId());
		
		}
		
	}



//================ Payment Service needs to validate the booking before charging the customer =================

//public boolean validateBooking(String bookingId) {
//
//  List<Seats> seats = seatsRepository.findByBookingIdOrderByIdAsc(bookingId);
//
//  if (seats.isEmpty()) {
//      return false;
//  }
//
//  LocalDateTime now = LocalDateTime.now();
//
//  return seats.stream().allMatch(seat ->"LOCKED".equals(seat.getStatus())
//          && seat.getLockedUntil() != null
//          && seat.getLockedUntil().isAfter(now)
//  );
//}