package com.example.hotel.repository;


import com.example.hotel.entity.Booking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookingRepository {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> findAll() {
        return bookings;
    }

    public void save(Booking booking) {
        bookings.add(booking);
    }
}