package com.eazybytes.loans.repository;

import com.eazybytes.loans.entity.Loans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;

@Repository
public interface LoansRespository extends JpaRepository<Loans, Long> {

    Optional<Loans> findByMobileNumber(String  mobileNumber);

    Optional<Loans> findByLoanNumber(String loanNumber);
}
