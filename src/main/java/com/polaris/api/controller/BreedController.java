package com.polaris.api.controller;

import com.polaris.api.model.BreedDto;
import com.polaris.api.model.UpsertNamedEntityDto;
import com.polaris.core.service.BreedService;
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

@Controller("/breeds")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BreedController extends BaseController {
    private final BreedService breedService;

    public BreedController(final BreedService breedService) {
        this.breedService = breedService;
    }

    @Post
    public HttpResponse<BreedDto> create(@Body @Nonnull @Valid UpsertNamedEntityDto upsertNamedEntityDto) {
        return responseCreatedIfNotNullOrElse(() -> breedService.create(upsertNamedEntityDto), HttpResponse::badRequest);
    }

    @Get("/{id}")
    public HttpResponse<BreedDto> read(@PathVariable @Positive int id) {
        return responseOkIfNotNullOrElse(() -> breedService.read(id), HttpResponse::notFound);
    }

    @Put("/{id}")
    public HttpResponse<BreedDto> update(@PathVariable @Positive int id, @Body @Nonnull @Valid UpsertNamedEntityDto upsertNamedEntityDto) {
        return responseOkIfNotNullOrElse(() -> breedService.update(id, upsertNamedEntityDto), HttpResponse::badRequest);
    }

    @Delete("/{id}")
    public HttpResponse<BreedDto> delete(@PathVariable @Positive int id) {
        return breedService.delete(id) ? HttpResponse.ok() : HttpResponse.badRequest();
    }
}
