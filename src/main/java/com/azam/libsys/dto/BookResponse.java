package com.azam.libsys.dto;

import java.util.UUID;

import lombok.Builder;

@Builder
public class BookResponse {

	private UUID id;
	private String numISBN;
	private String title;
	private String author;
	
	public BookResponse(UUID id, String numISBN, String title, String author) {
		this.id = id;
		this.numISBN = numISBN;
		this.title = title;
		this.author = author;
	}
	
	public BookResponse() {};
	
	public UUID getId() {return id;}
	public void setId(UUID id) {this.id = id;}
	
	public String getNumISBN() {return numISBN;}
	public void setNumISBN(String numISBN) {this.numISBN = numISBN;}
	
	public String getTitle() {return title;}
	public void setTitle(String title) {this.title = title;}
	
	public String getAuthor() {return author;}
	public void setAuthor(String author) {this.author = author;}
	
}
