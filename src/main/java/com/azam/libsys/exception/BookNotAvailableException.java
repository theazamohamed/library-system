package com.azam.libsys.exception;

@SuppressWarnings("serial")
public class BookNotAvailableException extends RuntimeException {
		public BookNotAvailableException(String title) {
			super("The book titled '" + title + "' is not available for borrowing.");
		}

}
