package org.example.a.exitpoint;


import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

public class PokemonClient {

    private final HttpClient client;
    private static final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";

    public PokemonClient() {
        // Configuramos o client com compressão e headers padrão
        this.client = HttpClient.create()
                .compress(true)
                .headers(h -> h.add(HttpHeaderNames.ACCEPT, HttpHeaderValues.APPLICATION_JSON));
    }

    /**
     * Busca os dados de um Pokémon pelo nome.
     * @param name Nome do Pokémon (String plana, ex: "pikachu")
     * @return Mono com o JSON de resposta em formato String
     */
    public Mono<String> fetchPokemonData(String name) {
        return client.get()
                .uri(BASE_URL + name.toLowerCase())
                .responseContent()
                .aggregate()
                .asString()
                .doOnError(e -> System.err.println("Erro ao buscar Pokémon: " + e.getMessage()))
                // Caso a API retorne 404 ou erro, tratamos aqui
                .onErrorResume(e -> Mono.just("{\"error\": \"Pokemon não encontrado ou API fora do ar\"}"));
    }
}