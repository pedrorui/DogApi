package com.polaris.core.mapper;

import com.polaris.api.model.BreedDto;
import com.polaris.api.model.KennellingCharacteristicDto;
import com.polaris.api.model.UpsertNamedEntityDto;
import com.polaris.data.domain.Breed;
import com.polaris.data.domain.KennellingCharacteristics;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NamedEntityMapper {
    BreedDto map(Breed breed);

    Breed upsertToBreed(UpsertNamedEntityDto upsertNamedEntityDto);

    KennellingCharacteristicDto map(KennellingCharacteristics kennellingCharacteristics);

    KennellingCharacteristics upsertToKennellingCharacteristics(UpsertNamedEntityDto upsertNamedEntityDto);
}
