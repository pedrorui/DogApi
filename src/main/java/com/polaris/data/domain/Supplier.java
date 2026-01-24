package com.polaris.data.domain;

import jakarta.annotation.Nullable;
import org.jdbi.v3.core.mapper.reflect.ColumnName;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class Supplier extends Entity {
    private final String name;
    private final String contactPerson;
    private final String phone;
    private final String email;
    private final String address;

    public Supplier(
        int supplierId,
        @ColumnName("supplier_name") String name,
        @Nullable String contactPerson,
        @Nullable String phone,
        @Nullable String email,
        @Nullable String address,
        @Nullable LocalDate dateDeleted,
        @Nullable @ColumnName("created_at") LocalDateTime dateCreated,
        @Nullable @ColumnName("updated_at") LocalDateTime dateUpdated
    ) {
        super(supplierId, dateDeleted, dateCreated, dateUpdated);
        this.name = name;
        this.contactPerson = contactPerson;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    @Nullable
    public String getContactPerson() {
        return contactPerson;
    }

    @Nullable
    public String getPhone() {
        return phone;
    }

    @Nullable
    public String getEmail() {
        return email;
    }

    @Nullable
    public String getAddress() {
        return address;
    }
}
