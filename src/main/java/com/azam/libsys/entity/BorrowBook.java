package com.azam.libsys.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity
@Table(name = "borrow_books")
public class BorrowBook {

	@Id
	@Column(name = "id", nullable = false, updatable = false)
	private UUID bookId;
	
	@Column(name = "borrower_email", nullable = false)
	private String borrowerEmail;
	
	@Column(name = "book_Isbn", nullable = false)
	private String bookIsbn;
	
	@Column(name = "book_title", nullable = false)
	private String bookTitle;
	
	@Column(name = "borrow_date", nullable = false)
	private LocalDateTime borrowDate;
		
	@Column(name = "return_date", nullable = false)
	private LocalDateTime returnDate;
	
	// === Getters & Setters ===
	public UUID getId() {return bookId;}
	public void setId(UUID id) {this.bookId = id;}
	
	public String getEmail() {return borrowerEmail;}
	public void setEmail(String email) {this.borrowerEmail = email;}
	
	public String getIsbn() {return bookIsbn;}
	public void setIsbn(String isbn) {this.bookIsbn = isbn;}
	
	public String getTitle() {return bookTitle;}
	public void setTitle(String title) {this.bookTitle = title;}
	
	public LocalDateTime getBorrowDate() {return borrowDate;}
	public void setBorrowDate(LocalDateTime borrowDate) {this.borrowDate = borrowDate;}
	
	public LocalDateTime getReturnDate() {return returnDate;}
	public void setReturnDate(LocalDateTime returnDate) {this.returnDate = returnDate;}
	
	
}
