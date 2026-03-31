package com.repaso.github.application.usecase;

import com.repaso.github.domain.model.GithubUser;
import com.repaso.github.domain.port.out.GithubPort;
import reactor.core.publisher.Mono;

public class GetGithubUserUseCase {

    private final GithubPort githubPort;

    public GetGithubUserUseCase(GithubPort githubPort) {
        this.githubPort = githubPort;
    }

    public Mono<GithubUser> execute(String username) {
        return githubPort.getGithubUser(username);
    }
}
