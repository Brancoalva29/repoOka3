package com.bdd.page.http;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;


public class PageHTTP {

    private Response response;
    private static final String BASE_URL = "https://petstore.swagger.io/v2";

    public void ejecutarPeticion(String metodo, String endpoint, String body) {
        RequestSpecification request = given().header("Content-Type", "application/json");

        if (body != null && !body.isEmpty()) {
            request.body(body);
        }

        switch (metodo.toUpperCase()) {
            case "POST":
                response = request.post(BASE_URL + endpoint);
                break;
            case "PUT":
                response = request.put(BASE_URL + endpoint);
                break;
            case "DELETE":
                response = request.delete(BASE_URL + endpoint);
                break;
            case "GET":
                response = request.get(BASE_URL + endpoint);
                break;
            default:
                throw new IllegalArgumentException("Método HTTP no soportado: " + metodo);
        }
    }

    public Response getResponse() {
        return response;
    }

}


