package com.satya.conversion.dto;

import java.time.LocalDateTime;
import java.util.Date;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Component
@Table(name = "currency_conversion_table")
public class CurrencyResponse {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String fromCurrency;
	private String toCurrency;
	private Double quantity;
	private Double conversionRate;
	private Double totalCalculatedAmount;
	private LocalDateTime localDateTime;
	
}
