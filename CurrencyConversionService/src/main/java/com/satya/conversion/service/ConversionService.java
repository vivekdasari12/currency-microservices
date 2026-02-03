package com.satya.conversion.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.satya.conversion.dto.CurrencyResponse;
import com.satya.conversion.feign.FeignClientCode;
import com.satya.conversion.model.CurrencyExchange;
import com.satya.conversion.model.CurrencyRequest;
import com.satya.conversion.repository.ConversionRepo;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class ConversionService {
	
	@Autowired
	CurrencyResponse currencyResponse;
	
	@Autowired
	ConversionRepo conversionRepo;
	
	@Autowired
	FeignClientCode feignClientCode;
	
	@Autowired
    private RestTemplate restTemplate; 
	
	 @Autowired
	 private WebClient.Builder webClientBuilder;
	
	@CircuitBreaker(name = "myCircuitBreaker",fallbackMethod = "fallBackconversion")
	public CurrencyResponse conversion(CurrencyRequest currencyRequest) {
		
      // Calling another micro service using ip address using RestTemplate
		
		/*	RestTemplate restTemplate = new RestTemplate();
		
		ResponseEntity<CurrencyExchange> forEntity =
			    restTemplate.getForEntity("http://localhost:1010/api/from/" + currencyRequest.getFromCurrency() + "/to/" + currencyRequest.getToCurrency(),
			    CurrencyExchange.class); 
		
		Double currencyRate = forEntity.getBody().getConversionRate(); */
		  
	// Calling another micro service using using application name using RestTemplate
		
		/*	   ResponseEntity<CurrencyExchange> response =
	                restTemplate.getForEntity(
	                    "http://CurrencyExchangeService/api/from/" 
	                    + currencyRequest.getFromCurrency() 
	                    + "/to/" 
	                    + currencyRequest.getToCurrency(),
	                    CurrencyExchange.class
	                );

	        CurrencyExchange currencyExchange = response.getBody();
	        Double currencyRate = currencyExchange.getConversionRate(); */
		
	//	Calling another micro service using ip address using webclient
		
		/*	WebClient webClient = WebClient.create("http://localhost:1010");
		
		CurrencyExchange block = webClient.get()
		         .uri("/api/from/{from}/to/{to}",currencyRequest.getFromCurrency(),currencyRequest.getToCurrency())
		         .retrieve()
		         .bodyToMono(CurrencyExchange.class)
		         .block();
		
		Double currencyRate = block.getConversionRate(); */

	
		// Calling another micro service using using application name using WebClient
	
		/*	 CurrencyExchange exchange = webClientBuilder.build()
	                .get()
	                .uri("http://CurrencyExchangeService/api/from/{from}/to/{to}",
	                        currencyRequest.getFromCurrency(),
	                        currencyRequest.getToCurrency())
	                .retrieve()
	                .bodyToMono(CurrencyExchange.class)
	                .block(); // 🔥 Executes the call synchronously 

        Double currencyRate = exchange.getConversionRate(); */
	
		// Calling another micro service using  using feignclient
			
				CurrencyExchange exchangeObject = feignClientCode.getExchangeObject(currencyRequest.getFromCurrency(), currencyRequest.getToCurrency());
				Double currencyRate = exchangeObject.getConversionRate(); 
		
		Double finalAmount = currencyRate * currencyRequest.getQuantity();
		currencyResponse.setFromCurrency(currencyRequest.getFromCurrency());
		currencyResponse.setToCurrency(currencyRequest.getToCurrency());
		currencyResponse.setQuantity(currencyRequest.getQuantity());
		currencyResponse.setConversionRate(currencyRate);
	    currencyResponse.setTotalCalculatedAmount(finalAmount);
	    currencyResponse.setLocalDateTime(LocalDateTime.now());
	    
	    return conversionRepo.save(currencyResponse);
	}
    
	public CurrencyResponse fallBackconversion(CurrencyRequest currencyRequest,Throwable throwable) {
		
			Double exchangeRate = 2.0;	
			
			currencyResponse.setFromCurrency(currencyRequest.getFromCurrency());
			currencyResponse.setToCurrency(currencyRequest.getToCurrency());
			currencyResponse.setQuantity(currencyRequest.getQuantity());
			currencyResponse.setConversionRate(exchangeRate);
		    currencyResponse.setTotalCalculatedAmount(exchangeRate * currencyRequest.getQuantity());
		    currencyResponse.setLocalDateTime(LocalDateTime.now());
		    
		    return conversionRepo.save(currencyResponse);
		} 
}
