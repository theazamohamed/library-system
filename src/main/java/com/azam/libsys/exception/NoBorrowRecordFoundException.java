package com.azam.libsys.exception;

@SuppressWarnings("serial")
public class NoBorrowRecordFoundException extends RuntimeException {
	public NoBorrowRecordFoundException(String email, String title) {
		super("No borrow record found for email '" + email + "' and title '" + title + "'.");
	}

}
