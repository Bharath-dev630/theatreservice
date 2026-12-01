
package com.bookmyshow.theatreservice.service;

import java.time.Duration;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.bookmyshow.theatreservice.dto.RedisBookingDetails;

import tools.jackson.databind.ObjectMapper;

@Service
public class RedisService {

	@Autowired
    private StringRedisTemplate redisTemplate;
	@Autowired
    private ObjectMapper objectMapper;

    

    // Generate Redis key
    public String getSeatKey(long showId, String seatNumber) {
        return "lockseat:" + showId + ":" + seatNumber;
    }

    // Customer ID is stored as the lock value
    public String getLockValue(String string) {
        return String.valueOf(string);
    }

    // Lock seat for 1 minute
    public boolean lockSeat(long showId,String seatNumber,String string) {

        String key = getSeatKey(showId, seatNumber);
        String value = getLockValue(string);

        return Boolean.TRUE.equals( redisTemplate.opsForValue().setIfAbsent(key,value,Duration.ofMinutes(2)));
    }

    // Check whether seat is locked by this customer
    public boolean isSeatLockedByBooking(long showId,String seatNumber,String customerId) {

        String key = getSeatKey(showId, seatNumber);

        String currentCustomerId = redisTemplate.opsForValue().get(key);

        return String.valueOf(customerId).equals(currentCustomerId);
    }

    // Release seat if it belongs to this customer
    public void releaseSeat(long showId,String seatNumber,String customerId) {

        String key = getSeatKey(showId, seatNumber);

        String currentCustomerId = redisTemplate.opsForValue().get(key);

        if (String.valueOf(customerId).equals(currentCustomerId)) {

            redisTemplate.delete(key);
        }
    }

    // Release all seats locked by this customer
    public void releaseAllSeats(long showId,List<String> seatNumbers,String customerId) {

        for (String seatNumber : seatNumbers) {

            releaseSeat(showId, seatNumber, customerId);
        }
    }

    // Get customer booking details
    public RedisBookingDetails getBookingDetails(String customerId) {

        String key = "BOOKING:" + customerId;

        String data = redisTemplate.opsForValue().get(key);

        if (data == null) {
            throw new RuntimeException("Customer booking not found");
        }

        try {
            return objectMapper.readValue(data,RedisBookingDetails.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve booking details", e);
        }
    }
    public void saveBookingDetails(String customerId, RedisBookingDetails booking) {

        String key = "BOOKING:" + customerId;

        try {
            String data = objectMapper.writeValueAsString(booking);

            redisTemplate.opsForValue().set(key,data,Duration.ofMinutes(2));

        } catch (Exception e) {
            throw new RuntimeException("Failed to save booking details", e);
        }
    }
}
