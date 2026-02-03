package com.satya.exchange.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.satya.exchange.model.CurrencyExchange;
import com.satya.exchange.repository.ExchangeRepo;
import com.satya.exchange.service.ExchangeService;

@RestController
@RequestMapping("/api")  
public class ExchangeController {

	@Autowired
	private ExchangeService exchangeService;
   

    @GetMapping("/from/{from}/to/{to}")
    public ResponseEntity<Object> getExchangeObject(
            @PathVariable("from") String from,
            @PathVariable("to") String to) {
    	CurrencyExchange exchangeObject = exchangeService.getExchangeObject(from,to);
    	if(exchangeObject!=null) {
    		return ResponseEntity.status(HttpStatus.OK)
                    .header("info", "Currency Exchange Data found")
                    .body(exchangeObject);
    	}
    	else {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .header("info", "Currency Exchange Data not found")
                    .body(exchangeObject);
    	}
    	
    }
    
}
