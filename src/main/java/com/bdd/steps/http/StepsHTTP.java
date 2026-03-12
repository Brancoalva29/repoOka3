package com.bdd.steps.http;

import com.bdd.page.http.PageHTTP;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;

import static org.hamcrest.Matchers.equalTo;

public class StepsHTTP {
    private PageHTTP pageHTTP = new PageHTTP();
    private String bodyPreparado;


    @Given("que preparo la orden")
    public void prepararOrden(String body) {
        this.bodyPreparado = body;
    }

    @When("envio la peticion {string} al endpoint {string}")
    public void envioPeticion(String metodo, String endpoint) {
        pageHTTP.ejecutarPeticion(metodo, endpoint, bodyPreparado);
    }

    @Then("la respuesta debe tener codigo {int}")
    public void validarCodigo(int statusCode) {
        pageHTTP.getResponse().then().statusCode(statusCode);

    }

    @And("imprimo el valor de la respuesta del api")
    public void imprimoValorApi(){
        System.out.println("Respuesta del API: ");
        Serenity.recordReportData()
                .withTitle("Respuesta del API")
                .andContents(pageHTTP.getResponse().prettyPrint());
    }

    @Then("el cuerpo debe contener el status {string}")
    public void validarBody(String status) {
        pageHTTP.getResponse().then().body("status", equalTo(status));
    }

}



