package org.example.a.adapters.in.routes;

import org.example.b.application.use.cases.ProcessMessageUseCase;
import org.example.a.adapters.in.ApiRouter;
import reactor.netty.http.server.HttpServerRoutes;

import java.util.Objects;

public class GreetRoute implements ApiRouter {
    private final ProcessMessageUseCase useCase;

    public GreetRoute(ProcessMessageUseCase useCase) {
        this.useCase = useCase;
    }

    public void accept(HttpServerRoutes routes) {
        routes.get(
                "/greet/{name}",
                (request, response) -> {
                    var name = request.param("name");
                    if (Objects.isNull(name)) {
                        return response
                                .status(400) // Bad Request via int
                                .sendString(useCase.execute("System", "Valor inválido!"));
                    }

                    return response
                            .status(200)
                            .sendString(useCase.execute(name, "U291IGZlbGl6IGNvbSBKZXN1cyE"));
                });
    }

}
