package com.satya.exchange.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.satya.exchange.model.CurrencyExchange;

public interface ExchangeRepo extends JpaRepository<CurrencyExchange, Long> {

	public Optional<CurrencyExchange> findByFromCurrencyAndToCurrency(String fromCurrency, String toCurrency);

}
