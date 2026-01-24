package com.polaris.api.model;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record SupplierDto(
        int id,
        String name,
        String contactPerson,
        String phone,
        String email,
        String address
) {}
