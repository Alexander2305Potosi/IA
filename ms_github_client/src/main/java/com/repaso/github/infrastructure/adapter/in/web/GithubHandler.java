package com.repaso.github.infrastructure.adapter.in.web;

import com.repaso.github.application.usecase.GetGithubUserUseCase;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class GithubHandler {
    private final GetGithubUserUseCase getGithubUserUseCase;

    public GithubHandler(GetGithubUserUseCase getGithubUserUseCase) {
        this.getGithubUserUseCase = getGithubUserUseCase;
    }

    public Mono<ServerResponse> getUser(ServerRequest request) {
        String username = request.pathVariable("username");
        return getGithubUserUseCase.execute(username)
                .flatMap(user -> ServerResponse.ok().bodyValue(user))
                .switchIfEmpty(ServerResponse.notFound().build());
    }
}
