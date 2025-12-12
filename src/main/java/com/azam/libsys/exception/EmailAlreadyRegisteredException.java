package com.azam.libsys.exception; 

@SuppressWarnings("serial")
public class EmailAlreadyRegisteredException extends RuntimeException {

    public EmailAlreadyRegisteredException(String email) {
        super("The email '" + email + "' is already registered.");
    }
}