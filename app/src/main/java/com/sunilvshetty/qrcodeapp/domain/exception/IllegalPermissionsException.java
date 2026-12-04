package com.sunilvshetty.qrcodeapp.domain.exception;

public class IllegalPermissionsException extends RuntimeException {
    public IllegalPermissionsException(String msg){
        super(msg);
    }
}
