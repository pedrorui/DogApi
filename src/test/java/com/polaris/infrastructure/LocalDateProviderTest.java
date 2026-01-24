package com.polaris.infrastructure;

import java.time.Clock;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class LocalDateProviderTest {
    @Test
    void verifyUTCClockIsSetSuccess() {
        ClockProvider clockProvider = new ClockProvider();
        LocalDateProvider localDateProvider = new LocalDateProvider(clockProvider);

        Clock clock = Clock.systemUTC();
        LocalDate expected = LocalDate.now(clock);

        assertThat(localDateProvider.getDate()).isEqualTo(expected);
    }
}
