package com.repaso.github.infrastructure.config;

import com.repaso.github.application.usecase.GetGithubUserUseCase;
import com.repaso.github.domain.port.out.GithubPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public GetGithubUserUseCase getGithubUserUseCase(GithubPort githubPort) {
        return new GetGithubUserUseCase(githubPort);
    }
}
