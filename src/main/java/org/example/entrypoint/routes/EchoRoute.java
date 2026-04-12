package org.example.entrypoint.routes;

import io.netty.handler.codec.http.HttpResponseStatus;
import org.example.application.ProcessMessageUseCase;
import org.example.entrypoint.ApiRouter;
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
