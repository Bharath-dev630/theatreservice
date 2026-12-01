package com.bookmyshow.theatreservice.dto;

import java.util.List;

public class RedisBookingDetails {
	
    private String customerId;
    private String customerName;
    private long customerNumber;
    private int showId;
    private List<String> seatNumbers;
    private double amount;
	public RedisBookingDetails() {
		super();
	}
	public RedisBookingDetails(String customerId, String customerName,long customerNumber, int showId,
			List<String> seatNumbers, double amount) {
		super();
//		this.bookingId = bookingId;
		this.customerId = customerId;
		this.customerName = customerName;
		this.showId = showId;
		this.seatNumbers = seatNumbers;
		this.amount = amount;
		this.customerNumber = customerNumber;
	}
	
	public long getCustomerNumber() {
		return customerNumber;
	}
	public void setCustomerNumber(long customerNumber) {
		this.customerNumber = customerNumber;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String string) {
		this.customerId = string;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getShowId() {
		return showId;
	}
	public void setShowId(int showId) {
		this.showId = showId;
	}
	public List<String> getSeatNumbers() {
		return seatNumbers;
	}
	public void setSeatNumbers(List<String> seatNumbers) {
		this.seatNumbers = seatNumbers;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
    
}
