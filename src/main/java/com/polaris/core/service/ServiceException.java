package com.polaris.core.service;

import jakarta.annotation.Nonnull;

public class ServiceException extends RuntimeException {
    public ServiceException(@Nonnull String message) {
        super(message);
    }

    public ServiceException(@Nonnull String format, Object... args) {
        this(String.format(format, args));
    }
}
