package com.polaris.infrastructure;

import jakarta.annotation.Nonnull;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public final class LoggerProvider {
    private final Logger defaultLogger;

    public LoggerProvider(final LoggerConfiguration configuration) {
        this(LoggerFactory.getLogger(configuration.name()));
    }

    public LoggerProvider(final Logger logger) {
        this.defaultLogger = logger;
    }

    @Nonnull
    public Logger getLogger() {
        return defaultLogger;
    }

    @Nonnull
    public Logger getLogger(final Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }
}