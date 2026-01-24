package com.polaris.infrastructure;

import io.micronaut.context.annotation.ConfigurationProperties;

@ConfigurationProperties("logger")
public record LoggerConfiguration(String name) {}
