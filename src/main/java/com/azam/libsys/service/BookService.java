package com.azam.libsys.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.azam.libsys.dto.BookRequest;
import com.azam.libsys.dto.BookResponse;
//import com.azam.libsys.dto.BookResponse;
import com.azam.libsys.entity.book;
import com.azam.libsys.enums.BookStatus;
import com.azam.libsys.repository.BookRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service	
public class BookService {
	
	private final BookRepository bookRepository;
	
	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	public List<BookResponse> getAllBooks() {
		List<book> books = bookRepository.findAll();
		return books.stream()
		        .map(this::mapToBookResponse)
		        .collect(Collectors.toList());
	}
	
	public List<BookResponse> getAvailableBooks() {
		List<book> books = bookRepository.findByStatus(BookStatus.AVAILABLE);
		return books.stream()
		        .map(this::mapToBookResponse)
		        .collect(Collectors.toList());
	}
	
	
	public List<BookResponse> searchBooksByIsbn(String numISBN) {
		List<book> books = bookRepository.findByIsbn(numISBN);
		return books.stream()
		        .map(this::mapToBookResponse)
		        .collect(Collectors.toList());
	}

	@Transactional
	public BookResponse createBook(@Valid BookRequest request) {
			//var checkBook = bookRepository.findByIsbn(request.getNumISBN());
			List<book> chckBook = bookRepository.findByIsbn(request.getNumISBN());
			Optional<book> checkBook = chckBook.stream().findFirst();
			
			book existBook = new book();
			book newBook = new book();
			
			if (checkBook.isPresent()) {
				existBook = checkBook.get();
				newBook.setNumISBN(existBook.getNumISBN());
				newBook.setTitle(existBook.getTitle());
				newBook.setAuthor(existBook.getAuthor());
				newBook.setStatus(BookStatus.AVAILABLE);
			} else {
				newBook.setNumISBN(request.getNumISBN());
				newBook.setTitle(request.getTitle());
				newBook.setAuthor(request.getAuthor());
				newBook.setStatus(BookStatus.AVAILABLE);
			}
		
			book savedBook = bookRepository.save(newBook);
			return mapToBookResponse(savedBook);
		}


	private BookResponse mapToBookResponse(book book1) {
		BookResponse dto = new BookResponse();
		
		dto.setId(book1.getId());
		dto.setNumISBN(book1.getNumISBN());
		dto.setTitle(book1.getTitle());
		dto.setAuthor(book1.getAuthor());
		
		return dto;
	}

	
}
