package com.GitHubApi.GitHubApi.service;

import com.GitHubApi.GitHubApi.dto.GitUserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class GitUserService {

    private static final String GIT_USER_URL = "https://api.github.com/users/{username}";

    @Autowired
    private RestTemplate restTemplate;

    public GitUserDTO BuscarUsuario(String username) {

        try {
            ResponseEntity<GitUserDTO> response = restTemplate.getForEntity(GIT_USER_URL, GitUserDTO.class, username);

            GitUserDTO gitUserDTO = response.getBody();

            if (username == null) {
                throw new RuntimeException("Username não existente!");
            }

            if (username.isEmpty()) {
                throw new IllegalArgumentException("Username não informado!");

            }

            return gitUserDTO;

        } catch (HttpClientErrorException | HttpServerErrorException e) {
            throw new RuntimeException("Erro ao se conectar com GitHubApi" + e.getMessage());
        }
    }
}

