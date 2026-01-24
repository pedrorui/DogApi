package com.polaris.core.mapper;

import com.polaris.api.model.*;
import com.polaris.data.domain.Dog;
import com.polaris.data.domain.DogKennellingCharacteristic;
import com.polaris.data.domain.filter.DogPageableCriteria;
import com.polaris.data.domain.filter.PageableCriteria;
import io.micronaut.data.model.Pageable;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDate;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DogMapper {
    @Mapping(source = "acquiredDate", target = "dateAcquired")
    Dog createDogToDog(CreateDogDto createDogDto);

    @Mapping(source="acquiredDate", target="dateAcquired")
    Dog updateDogToDog(UpdateDogDto updateDogDto);

    @Mapping(source="dateAcquired", target="acquiredDate")
    @Mapping(source = "dateDeleted", target = "deleted", defaultValue = "false")
    DogDto dogToDogDto(Dog dog);

    @Mapping(source = "pageable.size", target = "pageSize")
    @Mapping(source = "pageable.number", target = "pageNumber")
    DogPageableCriteria pageableDogFilterToDogPageableCriteria(DogFilter filter, Pageable pageable);

    @Mapping(source = "pageable.size", target = "pageSize")
    @Mapping(source = "pageable.number", target = "pageNumber")
    PageableCriteria pageableToPageableCriteria(Pageable pageable);

    @Mapping(source = "characteristicId", target = "id")
    DogKennellingCharacteristicDto map(DogKennellingCharacteristic characteristics);

    @Mapping(source = "id", target = "characteristicId")
    DogKennellingCharacteristic map(CreateDogKennellingCharacteristicDto characteristicsDto);

    default boolean mapDeletedDateToBoolean(final LocalDate date) {
        return date != null;
    }
}
