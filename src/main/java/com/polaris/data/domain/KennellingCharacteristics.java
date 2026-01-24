package com.polaris.data.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.annotation.Nullable;
import org.jdbi.v3.core.mapper.reflect.ColumnName;

public final class KennellingCharacteristics extends Entity {
    private final String name;
    private final String description;

    public KennellingCharacteristics(
        final Integer characteristicId,
        @ColumnName("characteristic_name") final String name,
        final String description,
        @Nullable final LocalDate dateDeleted,
        @Nullable @ColumnName("created_at") final LocalDateTime dateCreated,
        @Nullable @ColumnName("updated_at") final LocalDateTime dateUpdated
    ) {
        super(characteristicId, dateDeleted, dateCreated, dateUpdated);
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}

