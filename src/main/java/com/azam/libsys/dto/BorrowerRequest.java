package com.azam.libsys.dto;

public class BorrowerRequest {
	
	private String name;
	private String email;
	private String isbn;
	public String getTitle;
	
	//getter and setter
	public String getName() {return name;}
	public void setName(String name) {this.name = name;}
	
	public String getEmail() {return email;}
	public void setEmail(String email) {this.email = email;}
	
	public String getIsbn() {return isbn;}
	public void setIsbn(String isbn) {this.isbn = isbn;}
	
	public String getGetTitle() {return getTitle;}
	public void setGetTitle(String getTitle) {this.getTitle = getTitle;}

}
