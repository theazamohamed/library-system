package com.azam.libsys.entity;

import java.util.UUID;

import com.azam.libsys.enums.BookStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Books")
public class book {

	@Id
    @GeneratedValue(generator = "UUID")
	private UUID id;
	
	@Column(name = "book_isbn", nullable = false)
	String isbn;
	
	@Column(name = "book_title", nullable = false)
	String title;
	
	@Column(name = "book_author", nullable = false)
	String author;
	
	@Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BookStatus status; // available, borrowed, reserved
	
	//getters and setters
	public UUID getId() {return id;	}
	public void setId(UUID id) {this.id = id;	}
	
	public String getNumISBN() {return isbn;	}
	public void setNumISBN(String numISBN) {this.isbn = numISBN;	}
	
	public String getTitle() {return title;	}
	public void setTitle(String title) {this.title = title;	}
	
	public String getAuthor() {return author;	}
	public void setAuthor(String author) {this.author = author;	}
	
	public BookStatus getStatus() {return status;	}
	public void setStatus(BookStatus status) {this.status = status;	}

}
