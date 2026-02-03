package com.satya.conversion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.satya.conversion.dto.CurrencyResponse;

@Repository
public interface ConversionRepo extends JpaRepository<CurrencyResponse,Long> {

}
