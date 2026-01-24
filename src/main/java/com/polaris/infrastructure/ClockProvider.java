package com.polaris.infrastructure;

import java.time.Clock;

import jakarta.inject.Singleton;

@Singleton
public class ClockProvider {
    private final Clock clock;

    public ClockProvider() {
        this.clock = Clock.systemUTC();
    }

    public Clock getClock() {
        return clock;
    }
}
