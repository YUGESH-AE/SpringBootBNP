package com.example.springbootbnp.entity;


import com.example.springbootbnp.constants.TransferStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transfer",
uniqueConstraints = {
        @UniqueConstraint(columnNames = "idempotency_key")
})
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromAccount;

    private String toAccount;

    @Column(name = "idempotency_key",nullable = false)
    private String idempotencyKey;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private TransferStatus transferStatus;

    private LocalDateTime localDateTime;
}
