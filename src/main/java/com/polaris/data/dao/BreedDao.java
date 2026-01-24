package com.polaris.data.dao;

import com.polaris.data.domain.Breed;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;

@RegisterConstructorMapper(Breed.class)
public interface BreedDao extends CrudDao<Integer, Breed> {
}
