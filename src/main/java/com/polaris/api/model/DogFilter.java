package com.polaris.api.model;

import io.micronaut.core.annotation.Introspected;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.http.annotation.QueryValue;

@Introspected
public class DogFilter {
    @Nullable
    @QueryValue
    private final String name;

    @Nullable
    @QueryValue
    private final String breed;

    @Nullable
    @QueryValue
    private final String supplier;

    public DogFilter(final String name, final String breed, final String supplier) {
        this.name = name;
        this.breed = breed;
        this.supplier = supplier;
    }

    @Nullable
    public String getName() {
        return name;
    }

    @Nullable
    public String getBreed() {
        return breed;
    }

    @Nullable
    public String getSupplier() {
        return supplier;
    }
}
