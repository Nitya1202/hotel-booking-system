package com.hotel.hotelbooking.controller;

import com.hotel.hotelbooking.entity.Booking;
import com.hotel.hotelbooking.repository.BookingRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @GetMapping("/booking")
    public String bookingPage(Model model) {

        model.addAttribute("booking", new Booking());

        return "booking";
    }

}