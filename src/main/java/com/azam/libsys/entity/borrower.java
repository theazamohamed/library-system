package com.azam.libsys.entity;

import java.util.UUID;

import jakarta.persistence.*;

@Entity
@Table(name = "borrowers")
public class borrower {
	
	@Id
    @GeneratedValue(generator = "UUID")
	private UUID id;

	@Column(nullable = false)
	private String name;
	
	@Column(unique = true, nullable = false)
	private String email;
	
	//getter and setter
	public UUID getId() {return id;}
	public void setId(UUID id) {this.id = id;}
	
	public String getName() {return name;}
	public void setName(String name) {this.name = name;}
	
	public String getEmail() {return email;}
	public void setEmail(String email) {this.email = email;}	
	
}
