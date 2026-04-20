package org.example.a.adapters.in.routes;

import io.netty.handler.codec.http.HttpResponseStatus;
import org.example.b.application.use.cases.ProcessMessageUseCase;
import org.example.a.adapters.in.ApiRouter;
import reactor.netty.http.server.HttpServerRoutes;

public class EchoRoute implements ApiRouter {
    private final ProcessMessageUseCase useCase;

    public EchoRoute(ProcessMessageUseCase useCase) {
        this.useCase = useCase;
    }

    public void accept(HttpServerRoutes routes) {
        routes
            .post("/echo",
                (request, response) ->
                    response
                        .status(HttpResponseStatus.CREATED)
                        .sendString(request
                                        .receive()
                                        .asString()
                                        .flatMap(content -> useCase.execute("VmlzaXRhbnRl", content))));
    }

}
