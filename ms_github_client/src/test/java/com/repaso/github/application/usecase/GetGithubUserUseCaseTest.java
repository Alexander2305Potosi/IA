package com.repaso.github.application.usecase;

import com.repaso.github.domain.model.GithubUser;
import com.repaso.github.domain.port.out.GithubPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class GetGithubUserUseCaseTest {

    @Mock
    private GithubPort githubPort;

    @InjectMocks
    private GetGithubUserUseCase getGithubUserUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnGithubUser() {
        // Arrange
        GithubUser mockUser = new GithubUser("octocat", "The Octocat", "GitHub", "avatar.png", "github.com/octocat");
        when(githubPort.getGithubUser(anyString())).thenReturn(Mono.just(mockUser));

        // Act
        GithubUser result = getGithubUserUseCase.execute("octocat").block();

        // Assert
        assertNotNull(result);
        assertEquals("octocat", result.username());
        assertEquals("The Octocat", result.name());
    }
}
