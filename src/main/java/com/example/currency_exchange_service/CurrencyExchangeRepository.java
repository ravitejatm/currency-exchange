package com.example.currency_exchange_service;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CurrencyExchangeRepository extends JpaRepository<CurrencyExchange, Long> {


   CurrencyExchange findByFromAndTo(String from, String to);

}
