package com.polaris.data.dao;

import com.polaris.data.domain.DogKennellingCharacteristic;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.SqlBatch;

@UseClasspathSqlLocator
@RegisterConstructorMapper(DogKennellingCharacteristic.class)
public interface DogKennellingCharacteristicsDao {
    @SqlBatch
    void upsert(@Bind("dogId") int dogId, @BindBean DogKennellingCharacteristic... entity);
}
