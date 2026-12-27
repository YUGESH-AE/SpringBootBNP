package com.example.springbootbnp.service;

import com.example.springbootbnp.constants.TransferStatus;
import com.example.springbootbnp.entity.Account;
import com.example.springbootbnp.entity.Transfer;
import com.example.springbootbnp.repository.AccountRepository;
import com.example.springbootbnp.repository.TransferRepository;
import com.example.springbootbnp.request.TransferRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;

    public TransferService(AccountRepository accountRepository, TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }



    @Retryable(
            includes = TransientDataAccessException.class,
            maxRetries = 2,
            delay = 1000,
            multiplier = 2
    )
    @CircuitBreaker(
            name = "transferService",
            fallbackMethod = "transferFallback"
    )
    public Transfer transfer(TransferRequest request,String idempotencyKey){

        Optional<Transfer>existing=
                transferRepository
                        .findByIdempotencyKey(idempotencyKey);

        if(existing.isPresent()){
            return existing.get();
        }

        if(request.getFromAccount().equals(request.getToAccount())){
            throw new IllegalArgumentException("From and to account should not be same");
        }

        if(request.getAmount()==null||
        request.getAmount().signum()<=0){
            throw new IllegalArgumentException("Invalid Transfer Amount");
        }

        Account source=accountRepository
                .findByAccountNumber(request.getFromAccount())
                .orElseThrow(()->new RuntimeException("source account not found"));

        Account destination=accountRepository
                .findByAccountNumber(request.getToAccount())
                .orElseThrow(()->new RuntimeException("detination account not found"));


        if(source.getBalance().compareTo(request.getAmount())<=0){
            throw new RuntimeException("Insufficient balance");
        }

        source.setBalance(
                source.getBalance().subtract(request.getAmount())
        );

        destination.setBalance(
                destination.getBalance().add(request.getAmount())
        );

        Transfer transfer=new Transfer();
        transfer.setFromAccount(request.getFromAccount());
        transfer.setToAccount(request.getToAccount());
        transfer.setAmount(request.getAmount());
        transfer.setTransferStatus(TransferStatus.SUCCESS);
        transfer.setLocalDateTime(LocalDateTime.now());

        return transferRepository.save(transfer);
    }

    public String transferFallback(Exception ex){
        return "transfer service is temporarily down";
    }

    public Page<Transfer> fetchTransfers(int page,int size){

        Pageable pageable= PageRequest
                .of(
                        page,
                        size,
                        Sort.by("id").ascending()
                );

        return transferRepository.findAll(pageable);
    }
}
