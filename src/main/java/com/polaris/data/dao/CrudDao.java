package com.polaris.data.dao;

import com.polaris.data.domain.Entity;
import com.polaris.data.domain.filter.PageableCriteria;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.time.LocalDateTime;
import java.util.List;

@UseClasspathSqlLocator
public interface CrudDao<T, E extends Entity> {
    @SqlUpdate
    @GetGeneratedKeys
    T create(@BindBean E entity);

    @SqlQuery
    E read(@Bind("id") T id);

    @SqlUpdate
    void update(@BindBean E entity);

    @SqlUpdate
    void delete(@Bind("id") T id, LocalDateTime dateDeleted);

    @SqlQuery
    List<E> list(@BindBean PageableCriteria criteria);
}
