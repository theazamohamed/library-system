package com.azam.libsys.dto;

public class BookRequest {
	private String numISBN;
	private String title;
	private String author;
	
	public String getNumISBN() {
		return numISBN;
	}
	public void setNumISBN(String numISBN) {
		this.numISBN = numISBN;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
}
