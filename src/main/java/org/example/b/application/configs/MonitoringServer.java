package org.example.b.application.configs;

import reactor.core.publisher.Mono;
import reactor.netty.http.server.HttpServer;

import java.lang.management.ManagementFactory;

public class MonitoringServer {

    public static void start() {
        HttpServer.create()
                .port(8081) // Porta separada para monitoramento
                .route(routes -> routes
                        // Endpoint de Health
                        .get("/health", (request, response) ->
                                response.header("Content-Type", "application/json")
                                        .sendString(Mono.just("{\"status\": \"UP\"}"))
                        )
                        // Endpoint de Metrics (Padrão Prometheus)
                        .get("/metrics", (request, response) -> {
                            var runtime = Runtime.getRuntime();
                            long usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024;
                            long threads = ManagementFactory.getThreadMXBean().getThreadCount();

                            String metrics = """
                        # HELP app_memory_used_mb Memória utilizada em MB
                        app_memory_used_mb %d
                        # HELP app_threads_count Total de threads ativas
                        app_threads_count %d
                        """.formatted(usedMemory, threads);

                            return response.header("Content-Type", "text/plain; version=0.0.4")
                                    .sendString(Mono.just(metrics));
                        })
                )
                .bindNow(); // Inicia o servidor de forma síncrona no boot

        System.out.println("🚀 Reactor Netty Monitoring started on port 8081");
    }
}