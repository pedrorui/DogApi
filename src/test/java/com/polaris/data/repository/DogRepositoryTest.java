package com.polaris.data.repository;

import java.util.List;

import com.polaris.data.domain.Dog;
import com.polaris.data.domain.DogKennellingCharacteristic;
import com.polaris.data.domain.Gender;
import com.polaris.data.domain.Status;
import com.polaris.data.domain.filter.DogPageableCriteria;
import com.polaris.data.infrastructure.JdbiProvider;
import com.polaris.infrastructure.LocalDateProvider;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.jdbi.v3.core.statement.UnableToExecuteStatementException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;


@MicronautTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DogRepositoryTest {
    @Inject
    JdbiProvider jdbiProvider;

    @Inject
    LocalDateProvider dateProvider;

    private DogRepository dogRepository;

    @BeforeAll
    void init() {
        dogRepository = new DogRepository(jdbiProvider, dateProvider);
    }

    @Test
    void getDogByIdSuccess() {
        final Dog dog = dogRepository.read(1);

        assertThat(dog).isNotNull();
        assertThat(dog.getId()).isEqualTo(1);
        assertThat(dog.getDateDeleted()).isNull();
        assertThat(dog.getName()).isEqualTo("Rex");
    }

    @Test
    void getDogByIdNotFound() {
        final Dog dog = dogRepository.read(100);

        assertThat(dog).isNull();
    }

    @Test
    void searchDogByNameSuccess() {
        final DogPageableCriteria criteria = new DogPageableCriteria(1, 2, "Rex", null, null);
        final List<Dog> dogs = dogRepository.search(criteria);

        assertThat(dogs).isNotEmpty();
        assertThat(dogs).extracting(Dog::getName).containsExactly("Rex");
    }

    @Test
    void searchDogByBreedSuccess() {
        final DogPageableCriteria criteria = new DogPageableCriteria(1, 2, null, "German", null);
        final List<Dog> dogs = dogRepository.search(criteria);

        assertThat(dogs)
            .isNotEmpty()
            .hasSize(2);
        assertThat(dogs.get(1).getName()).isEqualTo("Luna");
        assertThat(dogs.get(1).getBreed().getName()).contains("German");
    }

    @Test
    void searchDogByNameAndBreedSuccess() {
        final DogPageableCriteria criteria = new DogPageableCriteria(1, 2, "Luna", "German", null);
        final List<Dog> dogs = dogRepository.search(criteria);

        assertThat(dogs)
            .isNotEmpty()
            .hasSize(1);
        assertThat(dogs.getFirst().getName()).isEqualTo("Luna");
        assertThat(dogs.getFirst().getBreed().getName()).contains("German");
    }

    @Test
    void createDogThrowsException() {
        final Dog dog = new Dog(
            null,
            "Cosmo",
            2,
            null,
            1,
            null,
            "K9-1001",
            Gender.FEMALE,
            dateProvider.getDate(),
            dateProvider.getDate(),
            Status.IN_TRAINING,
            null,
            null,
            null,
            null,
            null,
                null);

        assertThrowsExactly(UnableToExecuteStatementException.class, () -> dogRepository.create(dog));
    }

    @Test
    void createDogSuccess() {
        final List<DogKennellingCharacteristic> characteristics = List.of(
                new DogKennellingCharacteristic(null, null, 1, null, "Note 1"),
                new DogKennellingCharacteristic(null, null, 3, null, "Note 2")
        );

        final Dog dog = new Dog(
            null,
            "Cosmo",
            2,
            null,
            1,
            null,
            "K9-1100",
            Gender.FEMALE,
            dateProvider.getDate(),
            dateProvider.getDate(),
            Status.IN_TRAINING,
            null,
            null,
            null,
            null,
            null,
                characteristics);

        final Dog createdDog = dogRepository.create(dog);

        assertThat(createdDog).isNotNull();
        assertThat(createdDog.getCharacteristics()).isNotEmpty();
    }
}
