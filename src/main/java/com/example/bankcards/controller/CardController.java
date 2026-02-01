package com.example.bankcards.controller;

import com.example.bankcards.dto.response.CardResponse;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import com.example.bankcards.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    //Администратор создает новую карту
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CardResponse createCard (@RequestParam Long userId) {
        return cardService.createCard(userId);
    }

    //Администратор смотрит все карты
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Page<CardResponse> getAllCards (@RequestParam(required = false)
                                           CardStatus status, Pageable pageable) {
        return cardService.getAllCards(status,pageable);
    }
    // Пользователь смотрит свои карты
    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public Page<CardResponse> getMyCards (@AuthenticationPrincipal User user, Pageable pageable){
        return cardService.getUserCards(user,pageable);
    }

    // Администратор блокирует карту
    @PatchMapping("/{id}/block")
    @PreAuthorize("hasRole('ADMIN')")
    public void blockCard (@PathVariable Long id) {
        cardService.blockCard(id);
    }

    // Администратор активирует карту
    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public void activeCard (@PathVariable Long id) {
        cardService.activeCard(id);
    }

    // Пользователь запрашивает блокировку своей карты
    @PatchMapping("/{id}/request-block")
    @PreAuthorize("hasRole('USER')")
    public void requestBlock (@PathVariable Long id, @AuthenticationPrincipal User user) {
        cardService.requestBlock(id,user);
    }

    // Пользователь запрашивает баланс своей карты
    @PatchMapping("/{id}/balance")
    @PreAuthorize("hasRole('USER')")
    public void getBalance (@PathVariable Long id, @AuthenticationPrincipal User user) {
        cardService.getBalance(id,user);
    }
}
