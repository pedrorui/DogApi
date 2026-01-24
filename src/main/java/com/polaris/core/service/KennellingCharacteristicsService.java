package com.polaris.core.service;

import com.polaris.api.model.KennellingCharacteristicDto;
import com.polaris.api.model.UpsertNamedEntityDto;
import com.polaris.core.mapper.NamedEntityMapper;
import com.polaris.data.repository.KennellingCharacteristicsRepository;
import com.polaris.infrastructure.LoggerProvider;
import com.polaris.infrastructure.MapperFactory;
import jakarta.annotation.Nullable;
import jakarta.inject.Singleton;
import org.slf4j.Logger;

@Singleton
public class KennellingCharacteristicsService {
    private final NamedEntityMapper mapper;
    private final Logger logger;
    private final KennellingCharacteristicsRepository repository;


    public KennellingCharacteristicsService(
            final MapperFactory mapperFactory,
            final LoggerProvider loggerProvider,
            final KennellingCharacteristicsRepository repository
    ) {
        this.mapper = mapperFactory.getMapper(NamedEntityMapper.class);
        this.logger = loggerProvider.getLogger(this.getClass());

        this.repository = repository;
    }

    @Nullable
    public KennellingCharacteristicDto create(final UpsertNamedEntityDto upsertNamedEntityDto) {
        try {
            return mapper.map(
                    repository.create(mapper.upsertToKennellingCharacteristics(upsertNamedEntityDto))
            );
        } catch (Exception ex) {
            logger.error("Error creating breed", ex);
            throw new ServiceException("Error creating breed, message: %s", ex.getMessage());
        }
    }

    @Nullable
    public KennellingCharacteristicDto read(int characteristicId) {
        try {
            return mapper.map(repository.read(characteristicId));
        } catch (Exception ex) {
            logger.error("Unable to find breed", ex);
            throw new ServiceException("Error finding breed: %d, message: %s", characteristicId, ex.getMessage());
        }
    }

    @Nullable
    public KennellingCharacteristicDto update(int characteristicId, final UpsertNamedEntityDto upsertNamedEntityDto) {
        try {
            return mapper.map((
                    repository.update(mapper.upsertToKennellingCharacteristics(upsertNamedEntityDto)
                            .withId(characteristicId))
                    ));
        } catch (Exception ex) {
            logger.error("Error updating breed", ex);
            throw new ServiceException("Error updating breed: %d, message: %s", characteristicId, ex.getMessage());
        }
    }

    public boolean delete(int characteristicId) {
        try {
            repository.delete(characteristicId);
            return true;
        } catch (Exception ex) {
            logger.error("Error deleting breed", ex);
            throw new ServiceException("Error deleting breed: %d, message: %s", characteristicId, ex.getMessage());
        }
    }
}
