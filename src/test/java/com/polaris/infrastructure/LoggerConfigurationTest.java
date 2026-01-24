package com.polaris.infrastructure;

import io.micronaut.context.ApplicationContext;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@MicronautTest
public class LoggerConfigurationTest {
    @Test
    void readConfigurationSuccess() {
        Map<String, Object> items = Map.of("logger.name", "app");

        ApplicationContext context = ApplicationContext.run(items);
        LoggerConfiguration configuration = context.getBean(LoggerConfiguration.class);

        assertThat(configuration).isNotNull();
        assertThat(configuration.name()).isEqualTo("app");
    }
}