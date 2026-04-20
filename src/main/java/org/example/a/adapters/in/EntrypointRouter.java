package org.example.a.adapters.in;

import org.example.b.application.configs.MonitoringServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.netty.DisposableServer;
import reactor.netty.http.server.HttpServer;
import reactor.netty.http.server.HttpServerRoutes;

import java.util.Arrays;
import java.util.List;

public class EntrypointRouter {
    private static final Logger logger = LoggerFactory.getLogger(EntrypointRouter.class);

    private final HttpServer server;
    private DisposableServer runningServer;
    private final List<ApiRouter> routers;

    public EntrypointRouter(ApiRouter... apiRouter) {
        this.routers = Arrays.stream(apiRouter).toList();
        this.server = HttpServer.create()
                .port(8080)
                .route(this::accept);
    }

    public void startServer() {
        this.runningServer = server.bindNow();
        this.runningServer.onDispose().block();
        MonitoringServer.start();
    }

    public void stopServer() {
        logger.info("Gracefully shutting down the server...!");
        this.runningServer.disposeNow();
    }

    private void accept(HttpServerRoutes routes) {
        routers.forEach(router -> router.accept(routes));
    }
}
