package org.example.springbootrandomquotes.controller;


import org.example.springbootrandomquotes.service.QuoteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.PublicKey;

@RestController
public class QuteController {

    private final QuoteService quoteService;

    public QuteController(QuoteService quoteService){
        this.quoteService = quoteService;
    }

    @GetMapping("/q")
    public String getQuote(){
        return quoteService.getRandomQute();
    }

}