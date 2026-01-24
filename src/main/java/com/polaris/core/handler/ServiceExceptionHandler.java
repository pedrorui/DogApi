package com.polaris.core.handler;

import com.polaris.core.service.ServiceException;
import io.micronaut.context.annotation.Requires;
import io.micronaut.http.hateoas.Link;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.hateoas.JsonError;
import jakarta.inject.Singleton;

@Produces
@Singleton
@Requires(classes = {ServiceException.class, ExceptionHandler.class})
public class ServiceExceptionHandler implements ExceptionHandler<ServiceException, HttpResponse<JsonError>> {
    @Override
    public HttpResponse<JsonError> handle(HttpRequest request, ServiceException exception) {
        final JsonError error = new JsonError(exception.getMessage())
                .link(Link.SELF, Link.of(request.getUri()));

        return HttpResponse.<JsonError>badRequest()
                .body(error);
    }
}