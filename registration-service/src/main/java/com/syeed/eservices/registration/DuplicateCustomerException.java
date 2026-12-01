package com.syeed.eservices.registration;

public class DuplicateCustomerException extends RuntimeException {
    public DuplicateCustomerException(String civilId) {
        super("Customer with civil ID " + mask(civilId) + " already exists");
    }

    private static String mask(String id) {
        return "****" + id.substring(id.length() - 4);   // security: never show the full civil ID
    }
}