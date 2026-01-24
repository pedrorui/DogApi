package com.polaris.api.model;

import com.polaris.data.domain.Gender;
import com.polaris.data.domain.LeavingReason;
import com.polaris.data.domain.Status;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.List;

@Serdeable
public record UpdateDogDto(
        @NotBlank String name,
        @Positive int breedId,
        @Positive int supplierId,
        @NotBlank String badgeId,
        Gender gender,
        @PastOrPresent LocalDate birthDate,
        @PastOrPresent LocalDate acquiredDate,
        Status currentStatus,
        @Nullable LocalDate leavingDate,
        @Nullable LeavingReason leavingReason,
        @Nullable List<CreateDogKennellingCharacteristicDto> characteristics
) {}
