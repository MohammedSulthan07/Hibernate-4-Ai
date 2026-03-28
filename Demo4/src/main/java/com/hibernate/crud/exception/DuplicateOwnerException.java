package com.hibernate.crud.exception;

public class DuplicateOwnerException extends RuntimeException{
    public DuplicateOwnerException(String message){
        super(message);
    }
}
