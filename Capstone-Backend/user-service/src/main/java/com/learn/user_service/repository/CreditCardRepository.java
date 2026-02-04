package com.learn.user_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.user_service.model.CreditCard;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {

    List<CreditCard> findByCustomerId(Long customerId);
    List<CreditCard> findAll();
    long countByStatus(String status);

}

