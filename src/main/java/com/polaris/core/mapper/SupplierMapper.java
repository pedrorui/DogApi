package com.polaris.core.mapper;

import com.polaris.api.model.SupplierDto;
import com.polaris.api.model.UpsertSupplierDto;
import com.polaris.data.domain.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SupplierMapper {
    SupplierDto map(Supplier supplier);

    Supplier upsertToSupplier(UpsertSupplierDto upsertSupplierDto);
}
