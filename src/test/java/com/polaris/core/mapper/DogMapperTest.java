package com.polaris.core.mapper;

import com.polaris.api.model.CreateDogDto;
import com.polaris.api.model.DogDto;
import com.polaris.api.model.DogFilter;
import com.polaris.data.domain.Breed;
import com.polaris.data.domain.Dog;
import com.polaris.data.domain.Gender;
import com.polaris.data.domain.Status;
import com.polaris.data.domain.Supplier;
import com.polaris.data.domain.filter.DogPageableCriteria;
import io.micronaut.data.model.Pageable;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

public class DogMapperTest {
    private final DogMapper dogMapper = Mappers.getMapper(DogMapper.class);

    @Test
    void pageableDogFilterToDogPageableCriteriaAllPropertiesMappedSuccess() {
        Pageable pageable = Pageable.from(1,10);
        DogFilter filter = new DogFilter("name", "breed", "supplier");

        DogPageableCriteria criteria = dogMapper.pageableDogFilterToDogPageableCriteria(filter, pageable);

        assertThat(criteria).isNotNull();
        assertThat(criteria.getName()).isEqualTo("name");
        assertThat(criteria.getBreed()).isEqualTo("breed");
        assertThat(criteria.getSupplier()).isEqualTo("supplier");
        assertThat(criteria.getPageLimit()).isEqualTo(10);
        assertThat(criteria.getPageOffset()).isEqualTo(0);
    }

    @Test
    void pageableDogFilterToDogPageableCriteriaPartialPropertiesMappedSuccess() {
        Pageable pageable = Pageable.from(1,10);
        DogFilter filter = new DogFilter("name", null, null);

        DogPageableCriteria criteria = dogMapper.pageableDogFilterToDogPageableCriteria(filter, pageable);

        assertThat(criteria).isNotNull();
        assertThat(criteria.getName()).isEqualTo("name");
        assertThat(criteria.getBreed()).isNull();
        assertThat(criteria.getSupplier()).isNull();
        assertThat(criteria.getPageLimit()).isEqualTo(10);
        assertThat(criteria.getPageOffset()).isEqualTo(0);
    }

    @Test
    void dogFromCreateDogDtoMappingSuccess() {
        CreateDogDto createDogDto = new CreateDogDto(
            "name",
            2,
            3,
            "BADGE-K",
            Gender.FEMALE,
            LocalDate.parse("2025-10-01"),
            LocalDate.parse("2025-12-01"),
            Status.IN_TRAINING,
            null);

        Dog dog = dogMapper.createDogToDog(createDogDto);

        assertThat(dog).isNotNull();
        assertThat(dog.getId()).isNull();
        assertThat(dog.getName()).isEqualTo("name");
        assertThat(dog.getBadgeId()).isEqualTo("BADGE-K");
        assertThat(dog.getSupplierId()).isEqualTo(3);
        assertThat(dog.getSupplier()).isNull();
        assertThat(dog.getBreedId()).isEqualTo(2);
        assertThat(dog.getBreed()).isNull();
        assertThat(dog.getGender()).isEqualTo(Gender.FEMALE);
        assertThat(dog.getCurrentStatus()).isEqualTo(Status.IN_TRAINING);
        assertThat(dog.getBirthDate()).isNotNull();
    }

    @Test
    void dogDtoFromDogMappingSuccess() {
        Breed breed = new Breed(4, "Breed Name", "description",null, null, null);
        Supplier supplier = new Supplier(4, "Supplier Name", "john", "00000", "john@yahoo.com",  null, null, null, null);
        Dog dog = new Dog(
            2,
            "name",
            breed.getId(),
            breed,
            supplier.getId(),
            supplier,
            "K9",
            Gender.FEMALE,
            null,
            null,
            Status.IN_TRAINING,
            null,
            null,
            null,
            null,
            null,
                null);

        DogDto dogDto = dogMapper.dogToDogDto(dog);

        assertThat(dogDto).isNotNull();
        assertThat(dogDto.name()).isEqualTo("name");
        assertThat(dogDto.breed()).isNotNull();
        assertThat(dogDto.deleted()).isFalse();
    }
}
