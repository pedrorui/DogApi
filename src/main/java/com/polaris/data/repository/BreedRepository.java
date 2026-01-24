package com.polaris.data.repository;

import com.polaris.data.infrastructure.JdbiProvider;
import com.polaris.data.dao.BreedDao;
import com.polaris.data.domain.Breed;
import com.polaris.infrastructure.LocalDateProvider;
import io.micronaut.data.connection.annotation.Connectable;
import jakarta.inject.Singleton;

@Singleton
@Connectable
public class BreedRepository extends CrudRepository<Breed, BreedDao> {
    public BreedRepository(final JdbiProvider jdbiProvider, final LocalDateProvider localDateProvider) {
        super(BreedDao.class, jdbiProvider, localDateProvider);
    }
}
