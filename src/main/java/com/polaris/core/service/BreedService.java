package com.polaris.core.service;

import com.polaris.api.model.BreedDto;
import com.polaris.api.model.UpsertNamedEntityDto;
import com.polaris.core.mapper.NamedEntityMapper;
import com.polaris.data.repository.BreedRepository;
import com.polaris.infrastructure.LoggerProvider;
import com.polaris.infrastructure.MapperFactory;
import jakarta.annotation.Nullable;
import jakarta.inject.Singleton;
import org.slf4j.Logger;

@Singleton
public class BreedService {
    private final NamedEntityMapper mapper;
    private final Logger logger;
    private final BreedRepository repository;

    public BreedService(
            final MapperFactory mapperFactory,
            final LoggerProvider loggerProvider,
            final BreedRepository repository
    ) {
        this.mapper = mapperFactory.getMapper(NamedEntityMapper.class);
        this.logger = loggerProvider.getLogger(this.getClass());

        this.repository = repository;
    }

    @Nullable
    public BreedDto create(final UpsertNamedEntityDto upsertNamedEntityDto) {
        try {
            return mapper.map(
                    repository.create(mapper.upsertToBreed(upsertNamedEntityDto))
            );
        } catch (Exception ex) {
            logger.error("Error creating breed", ex);
            throw new ServiceException("Error creating breed, message: %s", ex.getMessage());
        }
    }

    @Nullable
    public BreedDto read(int breedId) {
        try {
            return mapper.map(repository.read(breedId));
        } catch (Exception ex) {
            logger.error("Unable to find breed", ex);
            throw new ServiceException("Error finding breed: %d, message: %s", breedId, ex.getMessage());
        }
    }

    @Nullable
    public BreedDto update(int breedId, final UpsertNamedEntityDto upsertNamedEntityDto) {
        try {
            return mapper.map(
                    repository.update(mapper.upsertToBreed(upsertNamedEntityDto)
                            .withId(breedId)
                    ));
        } catch (Exception ex) {
            logger.error("Error updating breed", ex);
            throw new ServiceException("Error updating breed: %d, message: %s", breedId, ex.getMessage());
        }
    }

    public boolean delete(int breedId) {
        try {
            repository.delete(breedId);
            return true;
        } catch (Exception ex) {
            logger.error("Error deleting breed", ex);
            throw new ServiceException("Error deleting breed: %d, message: %s", breedId, ex.getMessage());
        }
    }
}
