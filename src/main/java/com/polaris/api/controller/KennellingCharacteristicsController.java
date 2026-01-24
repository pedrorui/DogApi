package com.polaris.api.controller;

import com.polaris.api.model.UpsertNamedEntityDto;
import com.polaris.api.model.KennellingCharacteristicDto;
import com.polaris.core.service.KennellingCharacteristicsService;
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

@Controller("/kennellingcharacteristics")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class KennellingCharacteristicsController extends BaseController {
    private final KennellingCharacteristicsService service;

    public KennellingCharacteristicsController(final KennellingCharacteristicsService service) {
        this.service = service;
    }

    @Post
    public HttpResponse<KennellingCharacteristicDto> create(@Body @Nonnull @Valid UpsertNamedEntityDto upsertNamedEntityDto) {
        return responseCreatedIfNotNullOrElse(() -> service.create(upsertNamedEntityDto), HttpResponse::badRequest);
    }

    @Get("/{id}")
    public HttpResponse<KennellingCharacteristicDto> read(@PathVariable @Positive int id) {
        return responseOkIfNotNullOrElse(() -> service.read(id), HttpResponse::notFound);
    }

    @Put("/{id}")
    public HttpResponse<KennellingCharacteristicDto> update(@PathVariable @Positive int id, @Body @Nonnull @Valid UpsertNamedEntityDto upsertNamedEntityDto) {
        return responseOkIfNotNullOrElse(() -> service.update(id, upsertNamedEntityDto), HttpResponse::badRequest);
    }

    @Delete("/{id}")
    public HttpResponse<KennellingCharacteristicDto> delete(@PathVariable @Positive int id) {
        return service.delete(id) ? HttpResponse.ok() : HttpResponse.badRequest();
    }
}
