package com.bookmyshow.theatreservice.dto;


public class PaymentConfirmDto {

//    private String bookingId;
    private String customerId;
    private long customerNumber;
    private double amount;

//    public String getBookingId() {
//        return bookingId;
//    }
//
//    public void setBookingId(String bookingId) {
//        this.bookingId = bookingId;
//    }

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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
