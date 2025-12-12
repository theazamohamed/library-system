package com.azam.libsys.repository;

import java.util.List;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.azam.libsys.entity.book;
import com.azam.libsys.enums.BookStatus;

public interface BookRepository extends JpaRepository<book, UUID> {

	List<book> findByIsbn(String numISBN);

	List<book> findByStatus(BookStatus status);

}
