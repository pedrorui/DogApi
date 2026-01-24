package com.polaris.api.model;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;

@Serdeable
public record UpsertSupplierDto(
        @NotBlank String name,
        @NotBlank String contactPerson,
        @NotBlank String phone,
        @NotBlank String email,
        @Nullable String address
) {}
