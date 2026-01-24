package com.polaris.infrastructure;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class LoggerProviderTest {
    @Test
    void verifyLoggingSuccess() {


        final LoggerProvider provider = new LoggerProvider(LoggerFactory.getLogger(LoggerProviderTest.class));
        final Logger logger = provider.getLogger();

        logger.info("test message");

        assertThat(logger.getName()).isEqualTo("com.polaris.infrastructure.LoggerProviderTest");
    }
}
