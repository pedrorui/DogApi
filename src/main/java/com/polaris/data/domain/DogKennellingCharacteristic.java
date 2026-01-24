package com.polaris.data.domain;

import jakarta.annotation.Nullable;
import org.jdbi.v3.core.mapper.reflect.ColumnName;

public class DogKennellingCharacteristic {
    private final Integer id;
    private final Integer dogId;
    private final Integer characteristicId;
    private final String name;
    private final String notes;

    public DogKennellingCharacteristic(
        @Nullable @ColumnName("dog_characteristic_id") final Integer id,
        final Integer dogId,
        final Integer characteristicId,
        @ColumnName("characteristic_name") final String name,
        final String notes
    ) {
        this.id = id;
        this.dogId = dogId;
        this.characteristicId = characteristicId;
        this.name = name;
        this.notes = notes;
    }

    public Integer getId() {
        return id;
    }

    public Integer getDogId() {
        return dogId;
    }

    public Integer getCharacteristicId() {
        return characteristicId;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }
}
