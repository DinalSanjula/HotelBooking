package com.hilton.hotel.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String resource){
        super(String.format("Resource Not Found - %s with field - %s", resource));
    }
}
