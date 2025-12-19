package com.issueboard.issueboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;


@SpringBootApplication
@RestController
public class IssueboardApplication {

    public static void main(String[] args) {
        SpringApplication.run(IssueboardApplication.class, args);
    }

    @GetMapping("/")
    public List<Model> random(@RequestParam(required = false) String seed) {
        WebClient webClient = WebClient.create();
        List<Model> issues = webClient.get()
                .uri("https://jsonplaceholder.typicode.com/todos/1")
                .header("Accept", "application/vnd.github.v3+json")
                .retrieve()
                .bodyToFlux(Model.class)
                .collectList()
                .block();
        return issues != null ? issues : new ArrayList<>();
    }
    }
