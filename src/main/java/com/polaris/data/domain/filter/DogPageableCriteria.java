package com.polaris.data.domain.filter;

import jakarta.annotation.Nullable;

public final class DogPageableCriteria extends PageableCriteria {
    private final String name;
    private final String breed;
    private final String supplier;

    public DogPageableCriteria(int pageNumber, int pageSize, final String name, final String breed, final String supplier) {
        super(pageNumber, pageSize);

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
