package com.practice.microservices.currency_exchange_service.controller;

import com.practice.microservices.currency_exchange_service.entity.CurrencyExchange;
import com.practice.microservices.currency_exchange_service.repository.CurrencyExchangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class CurrencyExchangeController {

    @Autowired
    private CurrencyExchangeRepository currencyExchangeRepository;

    @Autowired
    private Environment environment;

    @GetMapping("/currency-exchange/from/{from}/to/{to}")
    public CurrencyExchange retriveExchangeValue(
            @PathVariable String from,
            @PathVariable String to
    ){

        //CurrencyExchange currencyExchange = new CurrencyExchange(1000L, from, to, BigDecimal.valueOf(95.5));

        CurrencyExchange currencyExchange =  currencyExchangeRepository.findByFromAndTo(from, to);

        String port = environment.getProperty("local.server.port");

        currencyExchange.setEnvironment(port);

       return currencyExchange;

    }

}
