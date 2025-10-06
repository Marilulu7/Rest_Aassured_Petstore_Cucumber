package com.nttdata.steps;

import net.serenitybdd.rest.SerenityRest;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.rest.SerenityRest.restAssuredThat;
import static org.hamcrest.CoreMatchers.equalTo;

public class CrearOrdenStep {

    private static String URL_BASE = "https://petstore3.swagger.io/api/v3/store/order";

    @Step("Crear orden en {0} en PetStore")
    public void crearOrdenStep(int petId, int quantity, String shipDate) {
        SerenityRest.given()
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .body("{\n" +
                        "  \"id\": 12,\n" +
                        "  \"petId\": " + petId + ",\n" +
                        "  \"quantity\": " + quantity + ",\n" +
                        "  \"shipDate\": \"" + shipDate + "\",\n" +
                        "  \"status\": \"placed\",\n" +
                        "  \"complete\": true\n" +
                        "}")
                .log().all()
                .post(URL_BASE)
                .then()
                .log().all();
    }

    @Step("Validar que el código de respuesta sea {0}")
    public void validarCodigoRespuesta(int statusCode) {
        restAssuredThat(response -> response.statusCode(statusCode));
    }

    @Step("Validar que el estado sea {0}")
    public void validarStatus(String expectedStatus) {
        restAssuredThat(response -> response.body("status", equalTo(expectedStatus)));
        System.out.println("Status devuelto: " + SerenityRest.lastResponse().body().path("status"));
    }
}