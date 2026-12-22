package com.example.springbootbnp.repository;

import com.example.springbootbnp.entity.Account;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AccountRepository
        extends JpaRepository<Account, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
select a from Account a where a.accountNumber=:accountNumber
""")
    Optional<Account> findByAccountNumber(String accountNumber);
}