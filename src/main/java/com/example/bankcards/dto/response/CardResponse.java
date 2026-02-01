package com.example.bankcards.dto.response;

import com.example.bankcards.entity.CardStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class CardResponse {
    private Long id;
    private String owner;
    private String cardNumber;
    private LocalDate expirationDate;
    private CardStatus status;
    private BigDecimal balance;
}
