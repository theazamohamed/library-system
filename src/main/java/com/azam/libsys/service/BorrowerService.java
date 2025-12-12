package com.azam.libsys.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.azam.libsys.dto.BorrowBookRequest;
import com.azam.libsys.dto.BorrowerRequest;
import com.azam.libsys.dto.BorrowerResponse;
import com.azam.libsys.entity.BorrowBook;
import com.azam.libsys.entity.book;
import com.azam.libsys.entity.borrower;
import com.azam.libsys.enums.BookStatus;
import com.azam.libsys.exception.BookNotAvailableException;
import com.azam.libsys.exception.EmailAlreadyRegisteredException;
import com.azam.libsys.exception.EmailNotRegisteredException;
import com.azam.libsys.exception.NoBorrowRecordFoundException;
import com.azam.libsys.repository.BookRepository;
import com.azam.libsys.repository.BorrowBookRepository;
import com.azam.libsys.repository.BorrowerRepository;

import jakarta.validation.Valid;

@Service
public class BorrowerService {
	
	private final BorrowerRepository borrowerRepository;
	private BookRepository bookRepository;
	private BorrowBookRepository borrowBookRepository;
	
	public BorrowerService(BorrowerRepository borrowerRepository, 
							BookRepository bookRepository,
							BorrowBookRepository borrowBookRepository) {
		this.borrowerRepository = borrowerRepository;
		this.bookRepository = bookRepository;
		this.borrowBookRepository = borrowBookRepository;
	}
	
	public List<borrower> getAllBorrowers() {
		return borrowerRepository.findAll();
	}
	
	public BorrowerResponse createBorrower(@Valid BorrowerRequest request) {
		var chckBorrower = borrowerRepository.findByEmail(request.getEmail());
		
		borrower newBorrower = new borrower();
		
		if (chckBorrower.isPresent()) {
			throw new EmailAlreadyRegisteredException(request.getEmail());
		} else {
			newBorrower.setName(request.getName());
			newBorrower.setEmail(request.getEmail());
			
			borrower savedBorrower = borrowerRepository.save(newBorrower);
			
			BorrowerResponse response = new BorrowerResponse();
			response.setId(savedBorrower.getId());
			response.setName(savedBorrower.getName());
			response.setEmail(savedBorrower.getEmail());
			
			return response;
		}
	}
	
	public String borrowBook(@Valid BorrowBookRequest request) {
		//Check the borrower email is registered
		var chckBorrower = borrowerRepository.findByEmail(request.getBorrowerEmail());
		
		if (chckBorrower.isPresent()) {

			//Check book availability - Only one copy will be fetched for borrowing
			List<book> bookCopies = bookRepository.findByIsbn(request.getBookIsbn());
			Optional<book> chckBook = bookCopies.stream()
				    .filter(b -> b.getStatus() == BookStatus.AVAILABLE)
				    .findFirst();
			
			if (chckBook.isPresent() && chckBook.get().getStatus().equals(BookStatus.AVAILABLE)) {
				var bookToBorrow = chckBook.get();
				var borrowerInfo = chckBorrower.get();
				
				//Update book status to Borrowed
				bookToBorrow.setStatus(BookStatus.BORROWED);
				bookRepository.save(bookToBorrow);
				
				//Create borrow record
				BorrowBook borrowRecord = new BorrowBook();
				borrowRecord.setId(chckBook.get().getId());
				borrowRecord.setEmail(borrowerInfo.getEmail());
				borrowRecord.setIsbn(chckBook.get().getNumISBN());
				borrowRecord.setTitle(chckBook.get().getTitle());
				borrowRecord.setBorrowDate(LocalDateTime.now());
				borrowRecord.setReturnDate(LocalDateTime.now().plusDays(14)); //2 weeks borrow period
				
				borrowBookRepository.save(borrowRecord);
				
				return "Book borrowed successfully by " + request.getBorrowerEmail();
				
			} else {
				throw new BookNotAvailableException(request.getBookTitle());
			}
			
		} else {
			throw new EmailNotRegisteredException(request.getBorrowerEmail());
		}
		
	}
	
	public String returnBook(@Valid BorrowBookRequest request) {
		//Check email
		var chckBorrower = borrowerRepository.findByEmail(request.getBorrowerEmail());
		
		if (chckBorrower.isPresent()) {
			//Find borrow record
			var borrowRecord = borrowBookRepository.findByBorrowerEmailAndBookIsbn(request.getBorrowerEmail(), request.getBookIsbn());
			
			if (borrowRecord.isPresent()) {
				var record = borrowRecord.get();
				
				//Update book status to AVAILABLE
				List<book> chckBook = bookRepository.findById(record.getId()).stream().toList();

				if (!chckBook.isEmpty()) {
					var bookToReturn = chckBook.get(0);
					bookToReturn.setStatus(BookStatus.AVAILABLE);
					bookRepository.save(bookToReturn);
					
					//Delete borrow record
					borrowBookRepository.delete(record);
					return "Book " + request.getBookTitle() + 
							" returned successfully by " + request.getBorrowerEmail();
					
				} else {
					throw new BookNotAvailableException(request.getBookTitle());
				}
			} else {
				throw new NoBorrowRecordFoundException(request.getBorrowerEmail(),request.getBookTitle());
			}
			
		} else {
			throw new EmailNotRegisteredException(request.getBorrowerEmail());
		}

	}
	

}
