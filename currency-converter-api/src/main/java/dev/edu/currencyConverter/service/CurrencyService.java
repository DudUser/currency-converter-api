package dev.edu.currencyConverter.service;

import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class CurrencyService {

    @Value("${api.key}")
    private String apiKey;

    private final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
            .writeTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
            .build();

    public double convert(String from, String to, double amount) throws IOException {
        from = from.toUpperCase();
        to = to.toUpperCase();

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount deve ser maior que zero");
        }

        String url = "https://api.apilayer.com/exchangerates_data/convert?to="
                + to + "&from=" + from + "&amount=" + amount;

        Request request = new Request.Builder()
                .url(url)
                .addHeader("apikey", apiKey)
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                String errorBody = response.body() != null ? response.body().string() : "Sem detalhes";
                throw new IOException("Erro ao converter: código HTTP " + response.code() + " - " + errorBody);
            }

            // O corpo da API vem como JSON, por exemplo: {"success":true,"result":56.42,...}
            String responseBody = response.body() != null ? response.body().string() : "";
            com.fasterxml.jackson.databind.JsonNode json = new com.fasterxml.jackson.databind.ObjectMapper()
                    .readTree(responseBody);

            return json.get("result").asDouble(); // garante que retorna double
        }
    }
}