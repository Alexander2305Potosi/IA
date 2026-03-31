package com.repaso.github.infrastructure.adapter.in.web;

import com.repaso.github.application.usecase.GetGithubUserUseCase;
import com.repaso.github.domain.model.GithubUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class GithubHandlerTest {

    private WebTestClient webTestClient;

    @Mock
    private GetGithubUserUseCase getGithubUserUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        GithubHandler handler = new GithubHandler(getGithubUserUseCase);
        GithubRouter router = new GithubRouter();
        webTestClient = WebTestClient.bindToRouterFunction(router.githubRoutes(handler)).build();
    }

    @Test
    void shouldReturnUserWhenExists() {
        GithubUser mockUser = new GithubUser("octocat", "The Octocat", "GitHub", "avatar.png", "github.com");
        when(getGithubUserUseCase.execute("octocat")).thenReturn(Mono.just(mockUser));

        webTestClient.get()
                .uri("/api/github/users/octocat")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.username").isEqualTo("octocat")
                .jsonPath("$.name").isEqualTo("The Octocat");
    }

    @Test
    void shouldReturnNotFoundWhenUserEmpty() {
        when(getGithubUserUseCase.execute(anyString())).thenReturn(Mono.empty());

        webTestClient.get()
                .uri("/api/github/users/unknown")
                .exchange()
                .expectStatus().isNotFound();
    }
}
