package com.learn.creditcard_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.learn.creditcard_service.model.CreditCard;
import com.learn.creditcard_service.service.CreditCardService;

@RestController
@RequestMapping("/admin/creditcard")
public class AdminCreditCardController {

    private final CreditCardService creditCardService;

    public AdminCreditCardController(CreditCardService creditCardService) {
        this.creditCardService = creditCardService;
    }

   
    // VIEW ALL CREDIT CARDS
  
    @GetMapping("/all")
    public List<CreditCard> getAllCards() {
        return creditCardService.getAllCards();
    }

   
    // APPROVE / REJECT CARD
  
    @PutMapping("/updateStatus/{cardId}")
    public CreditCard updateCardStatus(
            @PathVariable Long cardId,
            @RequestParam String status
    ) {
        return creditCardService.updateCardStatus(cardId, status);
    }
}

