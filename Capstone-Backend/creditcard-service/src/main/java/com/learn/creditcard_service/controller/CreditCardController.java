package com.learn.creditcard_service.controller;

import com.learn.creditcard_service.model.CreditCard;
import com.learn.creditcard_service.service.CreditCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/creditcard")
public class CreditCardController {

    @Autowired
    private CreditCardService creditCardService;

    @PostMapping("/applyCreditCard")
    public CreditCard applyCreditCard(@RequestBody CreditCard creditCard) {
        return creditCardService.applyCreditCard(creditCard);
    }

    @GetMapping("/viewCreditCard/{cardId}")
    public CreditCard getCreditCard(@PathVariable Long cardId) {
        return creditCardService.getCreditCardById(cardId);
    }

    @GetMapping("/viewCardsByUser/{customerId}")
    public List<CreditCard> getCardsByCustomer(@PathVariable Long customerId) {
        return creditCardService.getCardsByCustomer(customerId);
    }

    @PutMapping("/updateCardStatus/{cardId}")
    public CreditCard updateCardStatus(
            @PathVariable Long cardId,
            @RequestParam String status) {
        return creditCardService.updateCardStatus(cardId, status);
    }
}
