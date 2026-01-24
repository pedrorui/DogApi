package com.polaris.api.model;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;

@Serdeable
public record UpsertNamedEntityDto(
        @NotBlank String name,
        @NotBlank String description
) {}
