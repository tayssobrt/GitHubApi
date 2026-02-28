package com.GitHubApi.GitHubApi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GitUserDTO {
    private String login;
    private String name;
    private Integer public_repos;
    private Integer followers;
    private String location;
    private String bio;
}
