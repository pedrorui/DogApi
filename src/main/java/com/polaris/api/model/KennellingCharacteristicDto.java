package com.polaris.api.model;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record KennellingCharacteristicDto(int id, String name, String description) {
}
