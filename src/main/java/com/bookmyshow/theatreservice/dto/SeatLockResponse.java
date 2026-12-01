package com.bookmyshow.theatreservice.dto;

import java.time.LocalDateTime;
import java.util.List;

public class SeatLockResponse {

//    private String bookingId;
    private long showId;
    private List<String> seatNumbers;
    private double ticketPrice;
    private String message;
    private LocalDateTime expiresAt;
    private String customerId;
    
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String string) {
        this.customerId = string;
    }

    public long getShowId() {
        return showId;
    }

    public void setShowId(long showId2) {
        this.showId = showId2;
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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
}
