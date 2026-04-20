package org.example.a.adapters.out;


import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import java.text.MessageFormat;

public class CEPClient {

    private final HttpClient client;
    private static final String BASE_URL = "https://brasilapi.com.br";
    private static final String CEP_URI = "/api/cep/v2/{0}";

    public CEPClient() {
        // Configuramos o client com headers padrão
        this.client = HttpClient.create().secure().followRedirect(true)
                .headers(h ->
                        h.add(HttpHeaderNames.ACCEPT, HttpHeaderValues.APPLICATION_JSON));
    }

    /**
     * Busca os dados de um CEP pelo codigo.
     * @param cep codigo do cep no formato 12345678
     * @return Mono com o JSON de resposta em formato String
     */
    public Mono<String> fetchCEPData(String cep) {
        return client
                .baseUrl(BASE_URL)
                .get().uri(MessageFormat.format(CEP_URI,cep)).responseContent().aggregate().asString()
                .doOnError(e -> System.err.println("Erro ao buscar CEP: " + e.getMessage()))
                .onErrorResume(_ -> Mono.just("{\"error\": \"CEP não encontrado ou API fora do ar\"}"));
    }
}