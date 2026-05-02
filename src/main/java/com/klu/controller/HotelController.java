package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Hotel;
import com.klu.service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController 
{
    @Autowired
    private HotelService hotelService;

   
    @PostMapping("/add")
    public Hotel addHotel(@RequestBody Hotel hotel)
    {
        return hotelService.addHotel(hotel);
    }

    
    @PutMapping("/update/{id}")
    public Hotel updateHotel(@PathVariable Integer id, @RequestBody Hotel hotel)
    {
        return hotelService.updateHotel(id, hotel);
    }
}