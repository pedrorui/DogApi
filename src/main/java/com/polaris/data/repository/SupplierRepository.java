package com.polaris.data.repository;

import com.polaris.data.infrastructure.JdbiProvider;
import com.polaris.data.dao.SupplierDao;
import com.polaris.data.domain.Supplier;
import com.polaris.infrastructure.LocalDateProvider;
import io.micronaut.data.connection.annotation.Connectable;
import jakarta.inject.Singleton;

@Singleton
@Connectable
public class SupplierRepository extends CrudRepository<Supplier, SupplierDao> {
    protected SupplierRepository(final JdbiProvider jdbiProvider, final LocalDateProvider localDateProvider) {
        super(SupplierDao.class, jdbiProvider, localDateProvider);
    }
}
