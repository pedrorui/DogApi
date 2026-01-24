package com.polaris.core.service;

import java.time.LocalDate;

import com.polaris.api.model.CreateDogDto;
import com.polaris.api.model.DogDto;
import com.polaris.data.domain.Gender;
import com.polaris.data.domain.Status;
import com.polaris.data.repository.DogRepository;
import com.polaris.infrastructure.LoggerProvider;
import com.polaris.infrastructure.MapperFactory;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

@MicronautTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DogServiceTest {
    @Inject
    MapperFactory mapperFactory;

    @Inject
    LoggerProvider loggerProvider;

    @Inject
    DogRepository dogRepository;

    DogService dogService;

    @BeforeAll
    void init() {
        dogService = new DogService(mapperFactory, loggerProvider, dogRepository);
    }

    @Test
    void createDogSuccess() {
        final LocalDate date = LocalDate.now().minusDays(30);
        final CreateDogDto createDogDto = new CreateDogDto(
            "Cosmo",
            1,
            1,
            "K9-1010",
            Gender.MALE,
            date,
            date,
            Status.IN_TRAINING,
            null);

        final DogDto dog = dogService.create(createDogDto);

        assertThat(dog).isNotNull();
        assertThat(dog.id()).isNotNull();
        assertThat(dog.id()).isGreaterThan(0);
    }

    @Test
    void createDogFailureThrowsException() {
        final LocalDate date = LocalDate.now().minusDays(30);
        final CreateDogDto createDogDto = new CreateDogDto(
            "Cosmo",
            1,
            1,
            "K9-1001",
            Gender.MALE,
            date,
            date,
            Status.IN_TRAINING,
            null);

        assertThrowsExactly(ServiceException.class, () -> dogService.create(createDogDto));
    }
}
