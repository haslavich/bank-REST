package com.example.bankcards.service;

import com.example.bankcards.dto.response.CardResponse;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.BusinessException;
import com.example.bankcards.exception.NotFoundException;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.util.CardMaskUtil;
import com.example.bankcards.util.CardNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService{
    private final CardRepository cardRepository;
    private final UserRepository userRepository;


    @Override
    public CardResponse createCard(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь не найден"));
        Card card=new Card();
        card.setOwner(user);
        card.setCardNumber(CardNumberGenerator.generate());
        card.setExpirationDate(LocalDate.now().plusYears(3));
        card.setBalance(BigDecimal.ZERO);
        return toResponse(cardRepository.save(card));
    }

    @Override
    public Page<CardResponse> getAllCards(CardStatus cardStatus, Pageable pageable) {
        Page<Card> cards=(cardStatus==null)
                ? cardRepository.findAll(pageable)
                : cardRepository.findByStatus(cardStatus,pageable);
        return cards.map(this::toResponse);
    }

    @Override
    public Page<CardResponse> getUserCards(User user, Pageable pageable) {
         return cardRepository.findByOwner(user,pageable)
                .map(this::toResponse);
    }

    @Override
    public void blockCard(Long cardId) {
        Card card=getCard(cardId);
        card.setCardStatus(CardStatus.BLOCKED);
        cardRepository.save(card);
    }

    @Override
    public void activeCard(Long cardId) {
        Card card=getCard(cardId);
        card.setCardStatus(CardStatus.ACTIVE);
        cardRepository.save(card);
    }

    @Override
    public void requestBlock(Long cardId, User user) {
        Card card=getCard(cardId);
        if(!card.getOwner().getId().equals(user.getId())) {
            throw new BusinessException("Вы не владелец карты");
        }
        card.setCardStatus(CardStatus.BLOCKED);
        cardRepository.save(card);
    }

    @Override
    public CardResponse getBalance(Long cardId, User user) {
        Card card=getCard(cardId);
        if(!card.getOwner().getId().equals(user.getId())) {
            throw new BusinessException("Нет доступа к карте");
        }
        return toResponse(card);
    }
    private Card getCard(Long id){
        return cardRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Карта не найдена"));
    }

    private CardResponse toResponse(Card card){
        return CardResponse.builder()
                .id(card.getId())
                .owner(card.getOwner().getUsername())
                .cardNumber(CardMaskUtil.mask(card.getCardNumber()))
                .expirationDate(card.getExpirationDate())
                .balance(card.getBalance())
                .build();
    }
}
