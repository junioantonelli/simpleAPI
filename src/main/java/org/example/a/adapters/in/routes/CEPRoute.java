package org.example.a.adapters.in.routes;

import io.netty.handler.codec.http.HttpResponseStatus;
import org.example.a.adapters.in.ApiRouter;
import org.example.b.application.use.cases.CEPUseCase;
import org.example.b.application.use.cases.ProcessMessageUseCase;
import reactor.netty.http.server.HttpServerRoutes;

public class CEPRoute implements ApiRouter {
    private final CEPUseCase useCase;

    public CEPRoute(CEPUseCase useCase) {
        this.useCase = useCase;
    }

    public void accept(HttpServerRoutes routes) {
        routes
            .get("/cep/{cep}",
                (request, response) ->{
                    var cep = request.param("cep");
                    return response
                            .status(200)
                            .sendString(useCase.execute(cep));
            });
    }

}
