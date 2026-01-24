package com.polaris.data.repository;

import com.polaris.data.dao.DogKennellingCharacteristicsDao;
import com.polaris.data.domain.DogKennellingCharacteristic;
import com.polaris.data.domain.filter.DogPageableCriteria;
import com.polaris.data.infrastructure.JdbiProvider;
import com.polaris.data.domain.filter.PageableCriteria;
import com.polaris.data.dao.DogDao;
import com.polaris.data.domain.Dog;
import com.polaris.infrastructure.LocalDateProvider;
import io.micronaut.data.connection.annotation.Connectable;
import jakarta.inject.Singleton;

import java.util.List;

@Singleton
@Connectable
public class DogRepository extends CrudRepository<Dog, DogDao> {
    public DogRepository(final JdbiProvider jdbiProvider, final LocalDateProvider localDateProvider) {
        super(DogDao.class, jdbiProvider, localDateProvider);
    }

    @Override
    public Dog create(final Dog dog) {
        int id = execute().create(dog.withDateCreated(localDateProvider.getDateTime()));

        if (!dog.getCharacteristics().isEmpty()) {
            execute(DogKennellingCharacteristicsDao.class).upsert(id, dog.getCharacteristics().toArray(new DogKennellingCharacteristic[0]));
        }

        return read(id);
    }

    @Override
    public Dog update(final Dog dog) {
        execute().update(dog.withDateUpdated(localDateProvider.getDateTime()));

        if (!dog.getCharacteristics().isEmpty() && dog.getId() != null) {
            execute(DogKennellingCharacteristicsDao.class).upsert(dog.getId(), dog.getCharacteristics().toArray(new DogKennellingCharacteristic[0]));
        }

        return read(dog.getId());
    }

    public List<Dog> list(final PageableCriteria criteria) {
        final List<Integer> dogIds = execute().listIds(criteria);
        return execute().readIn(dogIds);
    }

    public List<Dog> search(final DogPageableCriteria criteria) {
        final List<Integer> dogIds = execute().search(criteria);
        return execute().readIn(dogIds);
    }
}
