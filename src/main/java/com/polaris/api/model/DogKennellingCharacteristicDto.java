package com.polaris.api.model;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record DogKennellingCharacteristicDto(int id, String name, String notes) {
}
