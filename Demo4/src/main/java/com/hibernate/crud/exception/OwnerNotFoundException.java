package com.hibernate.crud.exception;

public class OwnerNotFoundException extends Exception{
    public OwnerNotFoundException(String message){
        super(message);
    }
}
