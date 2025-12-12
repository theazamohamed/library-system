package com.azam.libsys.repository;

import java.util.Optional;
//import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

//import com.azam.libsys.dto.BorrowerResponse;
import com.azam.libsys.entity.borrower;

public interface BorrowerRepository extends JpaRepository<borrower, UUID> {
	Optional<borrower> findByEmail(String email);
}
