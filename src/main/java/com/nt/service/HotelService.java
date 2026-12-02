package com.nt.service;

import com.nt.dto.CheapestHotelResponse;
import com.nt.dto.HotelTotal;
import com.nt.entity.Hotel;
import com.nt.exceptions.HotelNotFoundException;
import com.nt.repository.HotelRepository;
import com.nt.util.InputParser;
import com.nt.util.InputParser.ParsedInput;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.util.Comparator;
import java.util.List;

@Service
public class HotelService {

    private final HotelRepository repo;
    private final InputParser parser;

    public HotelService(HotelRepository repo, InputParser parser) {
        this.repo = repo;
        this.parser = parser;
    }

    public CheapestHotelResponse findCheapestHotel(String input) {
        ParsedInput parsed = parser.parse(input);

        List<Hotel> hotels = repo.findAll();
        if (hotels.isEmpty()) {
            throw new HotelNotFoundException("No hotels available");
        }

        List<HotelTotal> totals = hotels.stream()
                .map(h -> new HotelTotal(h.getName(), h.getRating(), totalFor(h, parsed)))
                .toList();

        // lowest cost first; on tie, highest rating first
        HotelTotal best = totals.stream()
                .min(Comparator.comparingInt(HotelTotal::totalCost)
                        .thenComparing(Comparator.comparingInt(HotelTotal::rating).reversed()))
                .get();

        return new CheapestHotelResponse(best.hotelName(), best.totalCost(),
                parsed.customerType().name(), totals);
    }

    private int totalFor(Hotel hotel, ParsedInput parsed) {
        int sum = 0;
        for (DayOfWeek day : parsed.days()) {
            boolean weekend = day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
            sum += hotel.getRate(parsed.customerType(), weekend);
        }
        return sum;
    }
}