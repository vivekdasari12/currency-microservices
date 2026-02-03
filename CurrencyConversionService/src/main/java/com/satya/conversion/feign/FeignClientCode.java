package com.satya.conversion.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.satya.conversion.model.CurrencyExchange;

// Calling another microservice using ip address
	
	/* @FeignClient(name = "currency-exchange",url = "http://localhost:1010") */

//Calling another microservice using Application Name

	@FeignClient(name = "CurrencyExchangeService")
public interface FeignClientCode {
	@GetMapping("/api/from/{from}/to/{to}")
    public CurrencyExchange getExchangeObject(
            @PathVariable("from") String from,
            @PathVariable("to") String to);
}
