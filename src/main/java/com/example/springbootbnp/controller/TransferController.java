package com.example.springbootbnp.controller;

import com.example.springbootbnp.entity.Transfer;
import com.example.springbootbnp.request.TransferRequest;
import com.example.springbootbnp.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<Transfer> transfer(
            @Valid @RequestBody TransferRequest request,
            @RequestHeader("idempotencyKey")String idempotencyKey) {

      return ResponseEntity.ok( transferService.transfer(request,idempotencyKey));


    }
}