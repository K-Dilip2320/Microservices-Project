package com.practice.microservices.currency_conversion_service.controller;

import com.practice.microservices.currency_conversion_service.entity.CurrencyConversion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@RestController
public class CurrencyConversionControllerUsingWebClient {

    private final WebClient webClient;

    public CurrencyConversionControllerUsingWebClient(){
        this.webClient = WebClient.create("http://localhost:8000");
    }

    @GetMapping("/currency-conversion-sync/from/{from}/to/{to}/quantity/{quantity}")
    public CurrencyConversion getConversionAmountSynchronously(
            @PathVariable String from,
            @PathVariable String to,
            @PathVariable BigDecimal quantity
            ){

        CurrencyConversion currencyConversion = webClient.get()
                .uri("/currency-exchange/from/{from}/to/{to}", from, to)
                .retrieve()
                .bodyToMono(CurrencyConversion.class)
                .block();


        return new CurrencyConversion(
                currencyConversion.getId(),
                from,
                to,
                quantity,
                currencyConversion.getConversionMultiple(),
                quantity.multiply(currencyConversion.getConversionMultiple()),
                currencyConversion.getEnvironment()
        );

    }

    @GetMapping("/currency-conversion-async/from/{from}/to/{to}/quantity/{quantity}")
    public Mono<CurrencyConversion> getConversionAmountASynchronously(
            @PathVariable String from,
            @PathVariable String to,
            @PathVariable BigDecimal quantity
    ){

        return webClient.get()
                .uri("/currency-exchange/from/{from}/to/{to}", from , to)
                .retrieve()
                .bodyToMono(CurrencyConversion.class)
                .map(
                        currencyConversion -> {

                            return new CurrencyConversion(
                                    currencyConversion.getId(),
                                    from,
                                    to,
                                    quantity,
                                    currencyConversion.getConversionMultiple(),
                                    quantity.multiply(currencyConversion.getConversionMultiple()),
                                    currencyConversion.getEnvironment()
                            );

                        }
                );

    }


}
