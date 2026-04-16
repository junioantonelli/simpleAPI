package org.example.b.application.use.cases;

import org.example.c.domain.UserMessage;
import reactor.core.publisher.Mono;

public class ProcessMessageUseCase {

    public Mono<String> execute(String name, String rawContent) {
        return Mono.just(new UserMessage(name, rawContent))
                .map(UserMessage::formatResponse);
    }
}
