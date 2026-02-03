package com.satya.conversion.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class CurrencyRequest {

	private String fromCurrency;
	private String toCurrency;
	private Double quantity;
}
