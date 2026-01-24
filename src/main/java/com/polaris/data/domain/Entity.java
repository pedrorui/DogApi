package com.polaris.data.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.annotation.Nullable;

public abstract class Entity {
    private Integer id;
    private final LocalDate dateDeleted;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;

    protected Entity(final Integer id, final LocalDate dateDeleted, final LocalDateTime dateCreated, final LocalDateTime dateUpdated) {
        this.id = id;
        this.dateDeleted = dateDeleted;
        this.dateCreated = dateCreated;
        this.dateUpdated = dateUpdated;
    }

    @SuppressWarnings("unchecked")
    public <E extends Entity> E withId(final int id) {
        this.id = id;
        return (E) this;
    }

    @SuppressWarnings("unchecked")
    public <E extends Entity> E withDateCreated(final LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
        return (E) this;
    }

    @SuppressWarnings("unchecked")
    public <E extends Entity> E withDateUpdated(final LocalDateTime dateUpdated) {
        this.dateUpdated = dateUpdated;
        return (E) this;
    }

    @Nullable
    public Integer getId() {
        return id;
    }

    @Nullable
    public LocalDate getDateDeleted() {
        return dateDeleted;
    }

    @Nullable
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    @Nullable
    public LocalDateTime getDateUpdated() {
        return dateUpdated;
    }
}
