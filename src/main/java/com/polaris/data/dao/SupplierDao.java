package com.polaris.data.dao;

import com.polaris.data.domain.Supplier;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;

@RegisterConstructorMapper(Supplier.class)
public interface SupplierDao extends CrudDao<Integer, Supplier> {
}
