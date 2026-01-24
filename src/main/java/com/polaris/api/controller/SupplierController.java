
package com.polaris.api.controller;

import com.polaris.api.model.UpsertSupplierDto;
import com.polaris.api.model.SupplierDto;
import com.polaris.core.service.SupplierService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Consumes;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.annotation.Put;
import jakarta.annotation.Nonnull;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@Controller("/suppliers")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SupplierController extends BaseController {
    private final SupplierService supplierService;

    public SupplierController(final SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @Post
    public HttpResponse<SupplierDto> create(@Body @Nonnull @Valid UpsertSupplierDto upsertSupplierDto) {
        return responseCreatedIfNotNullOrElse(() -> supplierService.create(upsertSupplierDto), HttpResponse::badRequest);
    }

    @Get("/{id}")
    public HttpResponse<SupplierDto> read(@PathVariable @Positive int id) {
        return responseOkIfNotNullOrElse(() -> supplierService.read(id), HttpResponse::notFound);
    }

    @Put("/{id}")
    public HttpResponse<SupplierDto> update(@PathVariable @Positive int id, @Body @Nonnull @Valid UpsertSupplierDto upsertSupplierDto) {
        return responseOkIfNotNullOrElse(() -> supplierService.update(id, upsertSupplierDto), HttpResponse::badRequest);
    }

    @Delete("/{id}")
    public HttpResponse<SupplierDto> delete(@PathVariable @Positive int id) {
        return supplierService.delete(id) ? HttpResponse.ok() : HttpResponse.badRequest();
    }
}
