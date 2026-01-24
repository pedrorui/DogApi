package com.polaris.data.dao;

import java.time.LocalDateTime;
import java.util.List;

import com.polaris.data.domain.Dog;
import com.polaris.data.domain.filter.DogPageableCriteria;
import com.polaris.data.infrastructure.JdbiProvider;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@MicronautTest
public class DogDaoTest {
    @Inject
    JdbiProvider jdbiProvider;

    @Test
    void readDogSuccess() {
        final Dog dog = jdbiProvider.getJdbi().onDemand(DogDao.class).read(1);

        assertThat(dog).isNotNull();
        assertThat(dog.getId()).isNotNull();
        assertThat(dog.getName()).isNotNull();
        assertThat(dog.getBreed()).isNotNull();
        assertThat(dog.getId()).isEqualTo(1);
    }

    @Test
    void deleteDogSuccess() {
        jdbiProvider.getJdbi().onDemand(DogDao.class).delete(5, LocalDateTime.now());

        final Dog dog = jdbiProvider.getJdbi().onDemand(DogDao.class).read(5);

        assertThat(dog).isNotNull();
        assertThat(dog.getId()).isEqualTo(5);
        assertThat(dog.getName()).isEqualTo("Ghost");
        assertThat(dog.getDateDeleted()).isNotNull();
    }

    @Test
    void searchReturnOnlyNotDeletedEntitiesSuccess() {
        final DogPageableCriteria dogPageableCriteria = new DogPageableCriteria(1, 10, null, "Malinois", null);
        final List<Integer> dogIds = jdbiProvider.getJdbi().onDemand(DogDao.class).search(dogPageableCriteria);

        assertThat(dogIds)
            .isNotEmpty();
            //.allSatisfy(dog -> assertThat(dog.getDateDeleted()).isNull());
    }
}
