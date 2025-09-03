package com.vedprtpsingh.userservice.exceptions;

public class ResoureNotFoundException extends RuntimeException {
    public ResoureNotFoundException(){
        super("Resource not found on server");
    }
    public ResoureNotFoundException(String message){
        super(message);
    }
}
