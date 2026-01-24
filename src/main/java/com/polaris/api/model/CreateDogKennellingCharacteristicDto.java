package com.polaris.api.model;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Serdeable
public record CreateDogKennellingCharacteristicDto(
    @Positive int id,
    @NotBlank String notes
) {}
