package com.nt.controller;

import com.nt.dto.CheapestHotelRequest;
import com.nt.dto.CheapestHotelResponse;
import com.nt.service.HotelService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService service;

    public HotelController(HotelService service) { this.service = service; }

    @PostMapping("/cheapest")
    public CheapestHotelResponse cheapest(@Valid @RequestBody CheapestHotelRequest request) {
        return service.findCheapestHotel(request.input());
    }
}