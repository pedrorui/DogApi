package com.polaris.core.service;

import com.polaris.api.model.SupplierDto;
import com.polaris.api.model.UpsertSupplierDto;
import com.polaris.core.mapper.SupplierMapper;
import com.polaris.data.repository.SupplierRepository;
import com.polaris.infrastructure.LoggerProvider;
import com.polaris.infrastructure.MapperFactory;
import jakarta.annotation.Nullable;
import jakarta.inject.Singleton;
import org.slf4j.Logger;

@Singleton
public class SupplierService {
    private final SupplierMapper mapper;
    private final Logger logger;
    private final SupplierRepository repository;


    public SupplierService(final MapperFactory mapperFactory, final LoggerProvider loggerProvider, final SupplierRepository repository) {
        this.mapper = mapperFactory.getMapper(SupplierMapper.class);
        this.logger = loggerProvider.getLogger(this.getClass());

        this.repository = repository;
    }

    @Nullable
    public SupplierDto create(final UpsertSupplierDto upsertSupplierDto) {
        try {
            return mapper.map(
                    repository.create(mapper.upsertToSupplier(upsertSupplierDto))
            );
        } catch (Exception ex) {
            logger.error("Error creating supplier", ex);
            throw new ServiceException("Error creating supplier, message: %s", ex.getMessage());
        }
    }

    @Nullable
    public SupplierDto read(int supplierId) {
        try {
           return mapper.map(repository.read(supplierId));
        } catch (Exception ex) {
            logger.error("Unable to find supplier", ex);
            throw new ServiceException("Error finding supplier: %d, message: %s", supplierId, ex.getMessage());
        }
    }

    @Nullable
    public SupplierDto update(int supplierId, final UpsertSupplierDto upsertSupplierDto) {
        try {
            return mapper.map(
                    repository.update(mapper.upsertToSupplier(upsertSupplierDto)
                            .withId(supplierId)
                    ));
        } catch (Exception ex) {
            logger.error("Error updating supplier", ex);
            throw new ServiceException("Error updating supplier: %d, message: %s", supplierId, ex.getMessage());
        }
    }

    public boolean delete(int supplierId) {
        try {
            repository.delete(supplierId);
            return true;
        } catch (Exception ex) {
            logger.error("Error deleting supplier", ex);
            throw new ServiceException("Error deleting supplier: %d, message: %s", supplierId, ex.getMessage());
        }
    }
}
