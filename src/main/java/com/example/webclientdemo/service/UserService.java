package com.example.webclientdemo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;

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
                // Handle 4xx errors
                .onStatus(
                        status ->status.is4xxClientError(),
                        response ->response.bodyToMono(String.class)
                                .flatMap(errorBody ->
                                        Mono.error(new RuntimeException("client Error:" + errorBody)))
                )

                .onStatus(
                        status ->status.is5xxServerError(),
                        response->Mono.error(new RuntimeException("Server is down.Try again later"))
                )
                .bodyToMono(String.class)
                .retryWhen(
                        Retry.fixedDelay(3, Duration.ofSeconds(2))
                )





                .block();
     }


}
