package com.learn.creditcard_service.repository;

import com.learn.creditcard_service.model.CreditCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {

    List<CreditCard> findByCustomerId(Long customerId);

    long countByStatus(String status);
}
