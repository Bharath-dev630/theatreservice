package com.bookmyshow.theatreservice.dto;

import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class SeatBookingRequestDto {

	@NotNull(message = "Show ID is required")
    @Positive(message = "Show ID must be positive")
    private int showId;
	
	@NotEmpty(message = "Please select at least one seat")
    private List<String> seatNumbers;
    
	@NotBlank(message = "Customer ID is required")
    private String customerId;
    
	@Min(value = 6000000000L, message = "Customer number must start with 6, 7, 8, or 9")
    @Max(value = 9999999999L, message = "Customer number must contain exactly 10 digits")
    private long customerNumber;
    
	@NotBlank(message = "Customer name is required")
    @Size(min = 3, max = 20, message = "Customer name must be between 3 and 50 characters")
    private String customerName;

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

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public long getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(long customerNumber) {
        this.customerNumber = customerNumber;
    }
}
