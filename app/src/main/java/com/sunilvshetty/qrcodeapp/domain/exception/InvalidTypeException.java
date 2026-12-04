package com.sunilvshetty.qrcodeapp.domain.exception;

public class InvalidTypeException extends RuntimeException {
    public InvalidTypeException(String msg){
        super(msg);
    }
}
