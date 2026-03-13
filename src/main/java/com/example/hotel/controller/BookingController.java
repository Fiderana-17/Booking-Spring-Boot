package com.example.hotel.controller;

import com.example.hotel.entity.Booking;
import com.example.hotel.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {
    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Booking> getBookings() {
        return service.getAllBookings();
    }

    @PostMapping
    public List<Booking> createBooking(@RequestBody Booking booking) {
        return service.createBooking(booking);
    }
}