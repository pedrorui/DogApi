package com.polaris.data.repository;

import com.polaris.data.dao.CrudDao;
import com.polaris.data.domain.Entity;
import com.polaris.data.infrastructure.JdbiProvider;
import com.polaris.infrastructure.LocalDateProvider;
import org.jdbi.v3.core.Jdbi;

public abstract class CrudRepository<E extends Entity, C extends CrudDao<Integer, E>> {
    private final Class<C> daoClass;
    private final Jdbi jdbi;
    protected final LocalDateProvider localDateProvider;

    protected CrudRepository(final Class<C> daoClass, final JdbiProvider jdbiProvider, final LocalDateProvider localDateProvider) {
        this.daoClass = daoClass;
        this.jdbi = jdbiProvider.getJdbi();
        this.localDateProvider = localDateProvider;
    }

    protected C execute() {
        return execute(daoClass);
    }

    protected <X> X execute(Class<X> extensionType) {
        return jdbi.onDemand(extensionType);
    }

    public E create(final E entity) {
        int id = execute().create(
                entity.withDateCreated(localDateProvider.getDateTime())
        );
        return entity.withId(id);
    }

    public E read(final Integer entityId) {
        return execute().read(entityId);
    }

    public E update(final E entity) {
        execute().update(
                entity.withDateUpdated(localDateProvider.getDateTime())
        );
        return entity;
    }

    public void delete(final int entityId) {
        execute().delete(entityId, localDateProvider.getDateTime());
    }
}
