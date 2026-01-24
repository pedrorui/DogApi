package com.polaris.core.service;

import com.polaris.core.mapper.DogMapper;
import com.polaris.api.model.CreateDogDto;
import com.polaris.api.model.DogDto;
import com.polaris.api.model.DogFilter;
import com.polaris.api.model.UpdateDogDto;
import com.polaris.data.repository.DogRepository;
import com.polaris.infrastructure.LoggerProvider;
import com.polaris.infrastructure.MapperFactory;
import io.micronaut.data.model.Pageable;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.inject.Singleton;
import org.slf4j.Logger;

import java.util.List;

@Singleton
public class DogService {
    private final DogMapper mapper;
    private final Logger logger;
    private final DogRepository repository;

    public DogService(
            final MapperFactory mapperFactory,
            final LoggerProvider loggerProvider,
            final DogRepository repository
    ) {
        this.mapper = mapperFactory.getMapper(DogMapper.class);
        this.logger = loggerProvider.getLogger(this.getClass());

        this.repository = repository;
    }

    @Nullable
    public DogDto create(final CreateDogDto createDogDto) {
        try {
            return mapper.dogToDogDto(
                    repository.create(mapper.createDogToDog(createDogDto))
            );
        } catch (Exception ex) {
            logger.error("Error creating dog", ex);
            throw new ServiceException("Error creating dog, message: %s", ex.getMessage());
        }
    }

    @Nullable
    public DogDto read(int dogId) {
        try {
            return mapper.dogToDogDto(repository.read(dogId));
        } catch (Exception ex) {
            logger.warn("Unable to find dog", ex);
            throw new ServiceException("Error finding dog: %d, message: %s", ex, ex.getMessage());
        }
    }

    @Nullable
    public DogDto update(int dogId, final UpdateDogDto updateDogDto) {
        try {
            return mapper.dogToDogDto(
                    repository.update(
                            mapper.updateDogToDog(updateDogDto)
                                    .withId(dogId)
                    )
            );
        } catch (Exception ex) {
            logger.error("Error updating dog", ex);
            throw new ServiceException("Error updating dog: %d, message: %s", dogId, ex.getMessage());
        }
    }

    public boolean delete(int dogId) {
        try {
            repository.delete(dogId);
            return true;
        } catch (Exception ex) {
            logger.error("Error deleting dog", ex);
            throw new ServiceException("Error deleting dog: %d, message: %s", dogId, ex.getMessage());
        }
    }

    @Nonnull
    public List<DogDto> list(final Pageable pageable) {
        try {
            return repository.list(mapper.pageableToPageableCriteria(pageable))
                    .stream()
                    .map(mapper::dogToDogDto)
                    .toList();
        } catch (Exception ex) {
            logger.error("Unable to retrieve dog", ex);
            throw new ServiceException("Error listing dog, message: %s", ex.getMessage());
        }
    }

    @Nonnull
    public List<DogDto> search(final DogFilter filter, final Pageable pageable) {
        try {
            return repository.search(mapper.pageableDogFilterToDogPageableCriteria(filter, pageable))
                    .stream()
                    .map(mapper::dogToDogDto)
                    .toList();
        } catch (Exception ex) {
            logger.error("Unable to retrieve dog", ex);
            throw new ServiceException("Error searching dog, message: %s", ex.getMessage());
        }
    }
}
