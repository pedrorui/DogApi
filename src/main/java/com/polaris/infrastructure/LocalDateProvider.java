package com.polaris.infrastructure;

import jakarta.inject.Singleton;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Singleton
public final class LocalDateProvider {
    private final Clock clock;

    public LocalDateProvider(final ClockProvider clockProvider) {
        this.clock = clockProvider.getClock();
    }

    public LocalDate getDate() {
        return LocalDate.now(clock);
    }

    public LocalDateTime getDateTime() {
        return LocalDateTime.now(clock);
    }
}
