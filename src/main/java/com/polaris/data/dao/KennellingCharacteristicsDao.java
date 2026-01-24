package com.polaris.data.dao;

import com.polaris.data.domain.KennellingCharacteristics;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;

@RegisterConstructorMapper(KennellingCharacteristics.class)
public interface KennellingCharacteristicsDao extends CrudDao<Integer, KennellingCharacteristics> {
}
