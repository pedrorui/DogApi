package com.polaris.api.controller;

import java.util.List;

import com.polaris.api.model.DogDto;
import io.micronaut.core.type.Argument;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.specification.RequestSpecification;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@MicronautTest
public class DogControllerTest {
    @Inject
    @Client("/")
    HttpClient httpClient;

    @Test
    void readDogRequestSuccess() {
        HttpRequest<?> request = HttpRequest.GET("/dogs/1");
        DogDto response = httpClient.toBlocking().retrieve(request, DogDto.class);

        assertThat(response).isNotNull();
        assertThat(response.id()).isEqualTo(1);
    }

    @Test
    void searchDogByNameAndBreedRequestSuccess() {
        HttpRequest<?> request = HttpRequest.GET("/dogs?name=luna&breed=German&page=1&size=2");
        List<DogDto> response = httpClient.toBlocking().retrieve(request, Argument.listOf(DogDto.class));

        assertThat(response)
            .isNotNull()
            .isNotEmpty()
            .hasSize(1);
    }

    @Test
    void searchDogBydBreedRequestSuccess() {
        HttpRequest<?> request = HttpRequest.GET("/dogs?breed=German&page=1&size=3");
        List<DogDto> response = httpClient.toBlocking().retrieve(request, Argument.listOf(DogDto.class));

        assertThat(response)
            .isNotNull()
            .isNotEmpty()
            .hasSize(3);
    }

    @Test
    void readDogRequestFailureWithNotFound(RequestSpecification specification) {
        specification
            .when()
            .get("/api/dogs/100")
            .then()
            .statusCode(HttpResponse.notFound().code());
    }
}
