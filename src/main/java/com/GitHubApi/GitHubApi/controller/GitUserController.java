package com.GitHubApi.GitHubApi.controller;

import com.GitHubApi.GitHubApi.dto.GitUserDTO;
import com.GitHubApi.GitHubApi.service.GitUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class GitUserController {

    @Autowired
    private GitUserService gitUserService;

    @GetMapping("/{username}")
    public ResponseEntity<?> buscarUsuario(@PathVariable String username){
    try {
        GitUserDTO gitUser = gitUserService.BuscarUsuario(username);
        return ResponseEntity.ok(gitUser);
        } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    } catch (RuntimeException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
    }


}
