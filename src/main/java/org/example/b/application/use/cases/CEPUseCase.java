package org.example.b.application.use.cases;

import org.example.a.adapters.out.CEPClient;
import org.example.c.domain.UserMessage;
import reactor.core.publisher.Mono;

public class CEPUseCase {
    private final CEPClient cepClient;
    public CEPUseCase(CEPClient cepClient) {
        this.cepClient = cepClient;
    }

    public Mono<String> execute(String cep) {
        var response = cepClient.fetchCEPData(cep);
        return response;
    }
}
