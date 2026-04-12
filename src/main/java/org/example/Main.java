package org.example;

import org.example.entrypoint.ServerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    void main() {
        var server = ServerFactory.bootstrapServer();

        // Graceful Shutdown Hook
        Runtime.getRuntime().addShutdownHook(new Thread(server::stopServer, "shutdown-hook"));

        logger.info("Aplicação Nativa iniciada com sucesso na porta 8080...!");
        server.startServer();
    }
}
