package org.example;

import org.example.a.adapters.in.ServerFactory;
import org.example.b.application.configs.Banner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    void main() {
        var server = ServerFactory.bootstrapServer();

        // Graceful Shutdown Hook
        Runtime.getRuntime().addShutdownHook(new Thread(server::stopServer, "shutdown-hook"));
        logger.info(Banner.printBanner());
        logger.info("Simple API Nativa iniciada com sucesso na porta 8080...!");
        server.startServer();
    }
}
