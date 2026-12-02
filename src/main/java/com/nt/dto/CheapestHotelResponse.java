package com.nt.dto;

import java.util.List;

public record CheapestHotelResponse(String cheapestHotel, int totalCost, String customerType,
                                    List<HotelTotal> allHotels) { }