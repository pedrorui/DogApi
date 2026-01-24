package com.polaris.data.repository;

import com.polaris.data.dao.KennellingCharacteristicsDao;
import com.polaris.data.domain.KennellingCharacteristics;
import com.polaris.data.infrastructure.JdbiProvider;
import com.polaris.infrastructure.LocalDateProvider;
import io.micronaut.data.connection.annotation.Connectable;
import jakarta.inject.Singleton;

@Singleton
@Connectable
public class KennellingCharacteristicsRepository extends CrudRepository<KennellingCharacteristics, KennellingCharacteristicsDao> {
    protected KennellingCharacteristicsRepository(JdbiProvider jdbiProvider, LocalDateProvider localDateProvider) {
        super(KennellingCharacteristicsDao.class, jdbiProvider, localDateProvider);
    }
}
