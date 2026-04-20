package org.example.a.adapters.in;

import org.example.a.adapters.in.routes.CEPRoute;
import org.example.a.adapters.out.CEPClient;
import org.example.b.application.use.cases.CEPUseCase;
import org.example.b.application.use.cases.ProcessMessageUseCase;
import org.example.a.adapters.in.routes.EchoRoute;
import org.example.a.adapters.in.routes.GreetRoute;
import org.jspecify.annotations.NonNull;

public class ServerFactory {

    public static @NonNull EntrypointRouter bootstrapServer() {
        CEPClient client = new CEPClient();
        ProcessMessageUseCase useCase = new ProcessMessageUseCase();
        CEPUseCase cepUseCase = new CEPUseCase(client);
        GreetRoute greetRoute = new GreetRoute(useCase);
        EchoRoute echoRoute = new EchoRoute(useCase);
        CEPRoute cepRoute = new CEPRoute(cepUseCase);
        return new EntrypointRouter(greetRoute,echoRoute,cepRoute);
    }

}
