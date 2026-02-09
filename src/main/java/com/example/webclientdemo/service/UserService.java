package com.example.webclientdemo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class UserService {
    private final WebClient webClient;

    public UserService(WebClient webClient) {
        this.webClient = webClient;
    }
    public String getUser(){
        return webClient.get()
                .uri("/users/1")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
