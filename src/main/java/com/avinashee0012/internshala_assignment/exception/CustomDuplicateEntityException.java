package com.avinashee0012.internshala_assignment.exception;

public class CustomDuplicateEntityException extends RuntimeException{
    public CustomDuplicateEntityException(String message){
        super("Duplicate Entry: " +  message);
    }
}
