package com.example.bankcards.repository;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByOwner(User owner);// все карты юзера

    Page<Card> findByOwner(User owner, Pageable pageable); // карты юзера с постраничкой

    Page<Card> findByStatus(CardStatus cardStatus, Pageable pageable); // фильтр по статусу для АДМ

    boolean existByIdAndOwner(Long id,User owner); // проверка принадлежности карты
}
