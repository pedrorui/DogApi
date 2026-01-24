package com.polaris.api.model;

import com.polaris.data.domain.Gender;
import com.polaris.data.domain.LeavingReason;
import com.polaris.data.domain.Status;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.annotation.Nullable;

import java.time.LocalDate;
import java.util.List;

@Serdeable
public record DogDto(@Nullable Integer id,
                     String name,
                     BreedDto breed,
                     SupplierDto supplier,
                     String badgeId,
                     Gender gender,
                     LocalDate birthDate,
                     LocalDate acquiredDate,
                     Status currentStatus,
                     @Nullable LocalDate leavingDate,
                     @Nullable LeavingReason leavingReason,
                     boolean deleted,
                     @Nullable List<DogKennellingCharacteristicDto> characteristics) {
}
