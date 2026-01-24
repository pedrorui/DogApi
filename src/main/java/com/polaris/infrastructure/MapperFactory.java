package com.polaris.infrastructure;

import jakarta.inject.Singleton;
import org.mapstruct.factory.Mappers;

@Singleton
public final class MapperFactory {
    public <T> T getMapper(Class<T> clazz) {
        return Mappers.getMapper(clazz);
    }
}
