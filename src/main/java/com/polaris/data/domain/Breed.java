package com.polaris.data.domain;

import jakarta.annotation.Nullable;
import org.jdbi.v3.core.mapper.reflect.ColumnName;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class Breed extends Entity {
    private final String name;
    private final String description;

    public Breed(
        final Integer breedId,
        @ColumnName("breed_name") final String name,
        @Nullable final String description,
        @Nullable final LocalDate dateDeleted,
        @Nullable @ColumnName("created_at") final LocalDateTime dateCreated,
        @Nullable @ColumnName("updated_at") final LocalDateTime dateUpdated
    ) {
        super(breedId, dateDeleted, dateCreated, dateUpdated);
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    @Nullable
    public String getDescription() {
        return description;
    }
}
