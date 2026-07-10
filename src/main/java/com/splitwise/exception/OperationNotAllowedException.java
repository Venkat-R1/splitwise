package com.splitwise.exception;

public class OperationNotAllowedException extends Exception{

    public OperationNotAllowedException(String msg, Throwable cause){
        super(msg, cause);
    }

}
