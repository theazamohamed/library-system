package com.azam.libsys.controller;

//import java.util.List;

import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.azam.libsys.dto.BorrowBookRequest;
import com.azam.libsys.dto.BorrowerRequest;
import com.azam.libsys.dto.BorrowerResponse;
//import com.azam.libsys.entity.borrower;
import com.azam.libsys.service.BorrowerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {
	
	private final BorrowerService borrowerService;
	
	public BorrowerController(BorrowerService borrowerService) {
		this.borrowerService = borrowerService;
	}
	//@GetMapping("/all")
	//public ResponseEntity<List<borrower>> getAllBorrowers() {
	//	List<borrower> borrowers = borrowerService.getAllBorrowers();
	//	return ResponseEntity.ok(borrowers);
	//}
    
	@PostMapping("/register")
    public ResponseEntity<BorrowerResponse> createBorrower(@Valid @RequestBody BorrowerRequest request) {
    		BorrowerResponse addBorrower = borrowerService.createBorrower(request);
        return ResponseEntity.ok(addBorrower);
	}
	
	@PostMapping("/borrow")
		public ResponseEntity<String> borrowBook(@Valid @RequestBody BorrowBookRequest request) {
			String borrowBook = borrowerService.borrowBook(request);
		return ResponseEntity.ok(borrowBook);
	}
	
	@PostMapping("/return")
		public ResponseEntity<String> returnBook(@Valid @RequestBody BorrowBookRequest request) {
			String returnBook = borrowerService.returnBook(request);
		return ResponseEntity.ok(returnBook);
	}
}
