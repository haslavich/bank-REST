package com.example.bankcards.service;

import com.example.bankcards.dto.request.TransferRequest;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.Transaction;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.BusinessException;
import com.example.bankcards.exception.NotFoundException;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService{

    private final CardRepository cardRepository;
    private final TransactionRepository transactionRepository;

    @Override
    @Transactional
    public void transferBetweenOwnCards(TransferRequest request, User user) {
        if(request.getFromCardId().equals(request.getToCardId())) {
            throw new BusinessException ("Нельзя переводить на туже карту");
        }
        Card fromCard=getCard(request.getToCardId());
        Card toCard=getCard(request.getToCardId());

        if(!fromCard.getOwner().getId().equals(user.getId())
        || !toCard.getOwner().getId().equals(user.getId())){
            throw new BusinessException("Можно переводить только между своими картами");
        }
        if(fromCard.getCardStatus()!= CardStatus.ACTIVE || toCard.getCardStatus()!=CardStatus.ACTIVE) {
            throw new BusinessException ("Одна из карт заблокирована");
        }
        if (fromCard.getBalance().compareTo(request.getAmount())<0) {
            throw new BusinessException ("Недостаточно средств");
        }

        fromCard.setBalance(fromCard.getBalance().subtract(request.getAmount()));
        toCard.setBalance(toCard.getBalance().add(request.getAmount()));

        cardRepository.save(fromCard);
        cardRepository.save(toCard);

        Transaction transaction=new Transaction();
        transaction.setFromCard(fromCard);
        transaction.setToCard(toCard);
        transaction.setAmount(request.getAmount());
        transaction.setCreatedAt(LocalDateTime.now());
    }
    private Card getCard (Long id) {
        return cardRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Карта не найдена"));
    }
}
