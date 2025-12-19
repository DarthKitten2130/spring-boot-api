package com.issueboard.issueboard;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Todo(Long userId, Long id, String title, Boolean completed) { }

