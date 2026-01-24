package com.polaris.api.model;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record BreedDto(int id, String name, String description) {
}
