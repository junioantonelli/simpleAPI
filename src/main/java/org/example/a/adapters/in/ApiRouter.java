package org.example.a.adapters.in;

import reactor.netty.http.server.HttpServerRoutes;

public interface ApiRouter {
    void accept(HttpServerRoutes routes);
}
