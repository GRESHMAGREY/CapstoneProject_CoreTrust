package com.learn.creditcard_service.service;

import com.learn.creditcard_service.model.CreditCard;
import java.util.List;

public interface CreditCardService {

    CreditCard applyCreditCard(CreditCard creditCard);

    CreditCard getCreditCardById(Long cardId);

    List<CreditCard> getCardsByCustomer(Long customerId);

    CreditCard updateCardStatus(Long cardId, String status);

    List<CreditCard> getAllCards();
}
