package com.azam.libsys.dto;

public class BorrowBookRequest {

	String borrowerEmail;
	String bookIsbn;
	String bookTitle;
	
	public String getBorrowerEmail() {return borrowerEmail;}
	public void setBorrowerEmail(String borrowerEmail) {this.borrowerEmail = borrowerEmail;}
	
	public String getBookIsbn() {return bookIsbn;}
	public void setBookIsbn(String bookIsbn) {this.bookIsbn = bookIsbn;}
	
	public String getBookTitle() {return bookTitle;}
	public void setBookTitle(String bookTitle) {this.bookTitle = bookTitle;}
	
}
