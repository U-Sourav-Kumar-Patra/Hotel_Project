package com.nt.dto;

import jakarta.validation.constraints.NotBlank;

public record CheapestHotelRequest(@NotBlank(message = "input must not be blank") String input) { }