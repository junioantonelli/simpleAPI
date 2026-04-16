package org.example.a.entrypoint;

import org.example.b.application.use.cases.ProcessMessageUseCase;
import org.example.a.entrypoint.routes.EchoRoute;
import org.example.a.entrypoint.routes.GreetRoute;
import org.jspecify.annotations.NonNull;

public class ServerFactory {

    public static @NonNull EntrypointRouter bootstrapServer() {
        ProcessMessageUseCase useCase = new ProcessMessageUseCase();
        GreetRoute greetRoute = new GreetRoute(useCase);
        EchoRoute echoRoute = new EchoRoute(useCase);
        return new EntrypointRouter(greetRoute,echoRoute);
    }

}
