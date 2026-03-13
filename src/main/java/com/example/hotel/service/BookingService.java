package com.example.hotel.service;

import com.example.hotel.entity.Booking;
import com.example.hotel.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    public List<Booking> getAllBookings() {
        return repository.findAll();
    }

    public List<Booking> createBooking(Booking booking) {

        if (booking.getRoomNumber() < 1 || booking.getRoomNumber() > 9) {
            throw new RuntimeException("Les chambres doivent être entre 1 et 9");
        }

        for (Booking b : repository.findAll()) {
            if (b.getRoomNumber() == booking.getRoomNumber()
                    && b.getBookingDate().equals(booking.getBookingDate())) {

                throw new RuntimeException("Chambre déjà réservée pour cette date");
            }
        }

        repository.save(booking);
        return repository.findAll();
    }
}