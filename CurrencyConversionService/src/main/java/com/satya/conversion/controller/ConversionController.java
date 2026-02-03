package com.satya.conversion.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satya.conversion.dto.CurrencyResponse;
import com.satya.conversion.model.CurrencyRequest;
import com.satya.conversion.service.ConversionService;



@RestController
@RequestMapping("/api/v1/conversion")
@CrossOrigin(origins = "*")
public class ConversionController {
	
	@Autowired
	ConversionService conversionService;

	@PostMapping("/finalamount")
	public ResponseEntity<CurrencyResponse> currencyConversion(@RequestBody CurrencyRequest currencyRequest) {
		CurrencyResponse conversion = conversionService.conversion(currencyRequest);
		return ResponseEntity.ok(conversion);
	}
	
}
