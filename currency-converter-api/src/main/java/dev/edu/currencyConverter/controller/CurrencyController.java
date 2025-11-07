package dev.edu.currencyConverter.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import dev.edu.currencyConverter.service.CurrencyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/converter")
    public Map<String, Object> convert(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double amount) {

        Map<String, Object> response = new HashMap<>();
        response.put("from", from.toUpperCase());
        response.put("to", to.toUpperCase());
        response.put("amount", amount);

        try {
            double convertedValue = currencyService.convert(from, to, amount);
            response.put("result", convertedValue);
        } catch (Exception e) {
            response.put("error", "Erro ao conectar à API: " + e.getMessage());
        }

        return response;
    }
}