package com.nt.enums;

import com.nt.exceptions.InvalidInputException;

public enum CustomerType {
    REGULAR, REWARD;

    public static CustomerType from(String value) {
        try {
            return CustomerType.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            throw new InvalidInputException("Invalid customer type: '" + value + "'. Use REGULAR or REWARD.");
        }
    }
}