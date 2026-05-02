package com.klu.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Hotel;
import com.klu.repository.HotelRepository;

@Service
public class HotelService 
{
    @Autowired
    private HotelRepository hotelRepository;

    // ADD HOTEL
    public Hotel addHotel(Hotel hotel)
    {
        if(hotel.getHotelId() == null)
        {
            throw new RuntimeException("Hotel ID must not be null");
        }
        return hotelRepository.save(hotel);
    }

    // UPDATE HOTEL
    public Hotel updateHotel(Integer id, Hotel hotel)
    {
        Optional<Hotel> existing = hotelRepository.findById(id);

        if(existing.isPresent())
        {
            Hotel h = existing.get();

            h.setName(hotel.getName());
            h.setLocation(hotel.getLocation());
            h.setStatus(hotel.getStatus());
            h.setDate(hotel.getDate());
            h.setPricePerNight(hotel.getPricePerNight());

            return hotelRepository.save(h);
        }
        else
        {
            throw new RuntimeException("Hotel not found with ID: " + id);
        }
    }
}