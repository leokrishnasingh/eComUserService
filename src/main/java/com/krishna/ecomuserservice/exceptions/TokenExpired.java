package com.krishna.ecomuserservice.exceptions;

public class TokenExpired extends RuntimeException {
    public TokenExpired(String message) {
        super(message);
    }
}
