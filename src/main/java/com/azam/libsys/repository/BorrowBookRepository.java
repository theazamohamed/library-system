package com.azam.libsys.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.azam.libsys.entity.BorrowBook;

public interface BorrowBookRepository extends JpaRepository<BorrowBook, UUID> {
	
	Optional<BorrowBook> findByBorrowerEmailAndBookIsbn(String borrowerEmail, String bookIsbn);
}
