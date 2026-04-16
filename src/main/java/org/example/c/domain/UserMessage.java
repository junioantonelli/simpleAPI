package org.example.c.domain;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public record UserMessage(String name, String content) {
    public String formatResponse() {
        var nome = nameDecode(name);
        var conteudo = nameDecode(content);
        return "Olá %s! Sua mensagem foi: %s".formatted(nome, conteudo);
    }

    public String nameDecode(String name) {
        return new String(Base64.getDecoder().decode(name.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
    }
}
