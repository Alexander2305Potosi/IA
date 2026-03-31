package com.repaso.github.infrastructure.adapter.in.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class GithubRouter {

    @Bean
    public RouterFunction<ServerResponse> githubRoutes(GithubHandler githubHandler) {
        return route(GET("/api/github/users/{username}"), githubHandler::getUser);
    }
}
