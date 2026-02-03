package com.satya.exchange.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.satya.exchange.model.CurrencyExchange;
import com.satya.exchange.repository.ExchangeRepo;

@Service
public class ExchangeService  {

	 @Autowired
	    private ExchangeRepo exchangeRepo;
     @Cacheable(value = "currencyExchangeValue",key = "#from + '_' + #to")
	 public CurrencyExchange getExchangeObject(String from, String to) {
		 System.out.println("It is a database call retrive the values ");
		  Optional<CurrencyExchange> byFromCurrencyAndToCurrency =
	                exchangeRepo.findByFromCurrencyAndToCurrency(from, to);
		  if (byFromCurrencyAndToCurrency.isPresent()) {  
	            return byFromCurrencyAndToCurrency.get();
	            }
		  else {
			  return null;
		  }
		
	 }
}
