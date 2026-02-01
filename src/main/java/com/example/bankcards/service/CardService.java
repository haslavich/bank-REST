package com.example.bankcards.service;

import com.example.bankcards.dto.response.CardResponse;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

public interface CardService {

    CardResponse createCard(Long userId);

    Page<CardResponse> getAllCards (CardStatus cardStatus, Pageable pageable);

    Page<CardResponse> getUserCards (User user, Pageable pageable);

    void blockCard(Long cardId);

    void activeCard(Long cardId);

    void requestBlock(Long cardId, User user);

    CardResponse getBalance (Long cardId, User user);
}
