package com.azam.libsys.exception;

@SuppressWarnings("serial")
public class EmailNotRegisteredException extends RuntimeException  {
		public EmailNotRegisteredException(String email) {
		super("Email not registered: " + email);
	}
}
