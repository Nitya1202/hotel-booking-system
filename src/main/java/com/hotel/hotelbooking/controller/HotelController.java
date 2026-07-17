package com.hotel.hotelbooking.controller;

import com.hotel.hotelbooking.service.HotelService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("hotels", hotelService.getAllHotels());

        return "home";
    }
}