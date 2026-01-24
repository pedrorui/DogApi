package com.polaris.api.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.MutableHttpResponse;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public abstract class BaseController {
    protected  <T> HttpResponse<T> responseOkIfNotNullOrElse(final Supplier<T> expression, final Supplier<MutableHttpResponse<T>> orElse) {
        return responseSuccessOrElse(expression, HttpResponse::ok, orElse);
    }

    protected  <T> HttpResponse<T> responseCreatedIfNotNullOrElse(final Supplier<T> expression, final Supplier<MutableHttpResponse<T>> orElse) {
        return responseSuccessOrElse(expression, HttpResponse::created, orElse);
    }

    protected <T> HttpResponse<T> responseSuccessOrElse(final Supplier<T> expression, final Function<T, MutableHttpResponse<T>> success, final Supplier<MutableHttpResponse<T>> orElse) {
        final T result = expression.get();
        if (result != null) {
            return success.apply(result);
        }

        return orElse.get();
    }

    protected  <T> HttpResponse<List<T>> responseOkIfNotEmptyOrElse(final Supplier<List<T>> expression, final Supplier<MutableHttpResponse<List<T>>> orElse) {
        final List<T> result = expression.get();
        if (!result.isEmpty()) {
            return HttpResponse.ok(result);
        }

        return orElse.get();
    }
}
