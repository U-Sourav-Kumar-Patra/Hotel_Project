package com.nt.exceptions;

public class HotelNotFoundException extends RuntimeException {
    public HotelNotFoundException(String message) { super(message); }
}