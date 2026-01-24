package com.polaris.data.domain;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import org.jdbi.v3.core.mapper.Nested;
import org.jdbi.v3.core.mapper.reflect.ColumnName;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Dog extends Entity {
    private final String name;
    private final Integer breedId;
    private final Breed breed;
    private final Integer supplierId;
    private final Supplier supplier;
    private final String badgeId;
    private final Gender gender;
    private final LocalDate birthDate;
    private final LocalDate dateAcquired;
    private final Status currentStatus;
    private final LocalDate leavingDate;
    private final LeavingReason leavingReason;
    private List<DogKennellingCharacteristic>  characteristics;

    public Dog(
        @Nullable Integer dogId,
        String name,
        int breedId,
        @Nested Breed breed,
        int supplierId,
        @Nested Supplier supplier,
        String badgeId,
        Gender gender,
        LocalDate birthDate,
        LocalDate dateAcquired,
        Status currentStatus,
        @Nullable LocalDate leavingDate,
        @Nullable LeavingReason leavingReason,
        @Nullable LocalDate dateDeleted,
        @Nullable @ColumnName("created_at") LocalDateTime dateCreated,
        @Nullable @ColumnName("updated_at") LocalDateTime dateUpdated,
        @Nullable List<DogKennellingCharacteristic>  characteristics
    ) {
        super(dogId, dateDeleted, dateCreated, dateUpdated);
        this.name = name;
        this.breedId = breedId;
        this.breed = breed;
        this.supplierId = supplierId;
        this.supplier = supplier;
        this.badgeId = badgeId;
        this.gender = gender;
        this.birthDate = birthDate;
        this.dateAcquired = dateAcquired;
        this.currentStatus = currentStatus;
        this.leavingDate = leavingDate;
        this.leavingReason = leavingReason;
        this.characteristics = characteristics;
    }

    public Dog withCharacteristics(final List<DogKennellingCharacteristic> characteristics) {
        this.characteristics = characteristics;
        return this;
    }

    public String getName() {
        return name;
    }

    public Integer getBreedId() {
        return breedId;
    }

    @Nested
    public Breed getBreed() {
        return breed;
    }

    public Integer getSupplierId() {
        return supplierId;
    }

    @Nested
    public Supplier getSupplier() {
        return supplier;
    }

    public String getBadgeId() {
        return badgeId;
    }

    public Gender getGender() {
        return gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public LocalDate getDateAcquired() {
        return dateAcquired;
    }

    public Status getCurrentStatus() {
        return currentStatus;
    }

    @Nullable
    public LocalDate getLeavingDate() {
        return leavingDate;
    }

    @Nullable
    public LeavingReason getLeavingReason() {
        return leavingReason;
    }

    @Nonnull
    public List<DogKennellingCharacteristic> getCharacteristics() {
        if (characteristics == null) {
            return Collections.emptyList();
        }
        return characteristics;
    }

    public Dog addCharacteristic(final DogKennellingCharacteristic characteristic) {
        if (characteristics == null) {
            characteristics = new ArrayList<>();
        }

        characteristics.add(characteristic);
        return this;
    }
}
