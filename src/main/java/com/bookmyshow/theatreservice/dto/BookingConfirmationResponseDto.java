package com.bookmyshow.theatreservice.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class BookingConfirmationResponseDto {

    private long showId;
    private String movieName;
    private LocalDate showDate;
    private LocalTime showTime;
    private String language;
    private int screenNumber;
    private String theatreName;
    private List<String> seatNumbers;
    private double ticketPrice;
    private String customerName;
    private String customerId;
    private long customerNumber;
    private double convenienceFee;
    private double totalAmount;
    private LocalDateTime bookingDate;
    private int ticketId;
    private int numberOfSeats;

    public int getNumberOfSeats() {
		return numberOfSeats;
	}

	public void setNumberOfSeats(int numberOfSeats) {
		this.numberOfSeats = numberOfSeats;
	}

	public int getTicketId() {
		return ticketId;
	}

	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}

	public LocalDateTime getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}

	public double getConvenienceFee() {
		return convenienceFee;
	}

	public void setConvenienceFee(double convenienceFee) {
		this.convenienceFee = convenienceFee;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public long getCustomerNumber() {
		return customerNumber;
	}

	public void setCustomerNumber(long customerNumber) {
		this.customerNumber = customerNumber;
	}

	public long getShowId() {
        return showId;
    }

    public void setShowId(long ShowId) {
        this.showId = ShowId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public void setShowDate(LocalDate showDate) {
        this.showDate = showDate;
    }

    public LocalTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalTime showTime) {
        this.showTime = showTime;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getScreenNumber() {
        return screenNumber;
    }

    public void setScreenNumber(int screenNumber) {
        this.screenNumber = screenNumber;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }

    public List<String> getSeatNumbers() {
        return seatNumbers;
    }

    public void setSeatNumbers(List<String> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double totalPrice) {
        this.ticketPrice = totalPrice;
    }
    
    public String getCustomerName() {
    	return customerName;
    }
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
		
	}
	
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String string) {
		this.customerId = string;
	}
}
