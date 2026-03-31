package com.repaso.github.domain.model;

public record GithubUser(
                String username,
                String name,
                String company,
                String avatarUrl,
                String profileUrl) {
}