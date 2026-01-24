package com.polaris.api.controller;

import com.polaris.core.service.DogService;
import com.polaris.api.model.CreateDogDto;
import com.polaris.api.model.DogDto;
import com.polaris.api.model.DogFilter;
import com.polaris.api.model.UpdateDogDto;
import io.micronaut.data.model.Pageable;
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
import io.micronaut.http.annotation.RequestBean;
import jakarta.annotation.Nonnull;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import java.util.List;

@Controller("/dogs")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class DogController extends BaseController {
    private final DogService dogService;

    public DogController(final DogService dogService) {
        this.dogService = dogService;
    }

    @Post
    public HttpResponse<DogDto> create(@Body @Nonnull @Valid CreateDogDto createDogDto) {
        return responseCreatedIfNotNullOrElse(() -> dogService.create(createDogDto), HttpResponse::badRequest);
    }

    @Get
    public HttpResponse<List<DogDto>> search(@RequestBean DogFilter filter, Pageable pageable) {
        return responseOkIfNotEmptyOrElse(() -> dogService.search(filter, pageable), HttpResponse::notFound);
    }

    @Get("/{id}")
    public HttpResponse<DogDto> read(@PathVariable @Positive int id) {
        return responseOkIfNotNullOrElse(() -> dogService.read(id), HttpResponse::notFound);
    }

    @Get("/dogs")
    public HttpResponse<List<DogDto>> list(Pageable pageable) {
        return responseOkIfNotEmptyOrElse(() -> dogService.list(pageable), HttpResponse::notFound);
    }

    @Put("/{id}")
    public HttpResponse<DogDto> update(@PathVariable @Positive int id, @Body @Nonnull @Valid UpdateDogDto updateDogDto) {
        return responseOkIfNotNullOrElse(() -> dogService.update(id, updateDogDto), HttpResponse::badRequest);
    }

    @Delete("/{id}")
    public HttpResponse<DogDto> delete(@PathVariable @Positive int id) {
        return dogService.delete(id) ? HttpResponse.ok() : HttpResponse.badRequest();
    }
}
