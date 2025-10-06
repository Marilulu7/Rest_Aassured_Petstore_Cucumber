package com.nttdata.glue;

import com.nttdata.steps.CrearOrdenStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class CrearOrdenStepDef {

    @Steps
    CrearOrdenStep crearOrdenStep;

    @When("creo el orden de mascota petId {int}, quantity {int}, shipDate {string}")
    public void creoElOrdenDeMascotaPetIdQuantityShipDate(int petId, int quantify, String shipDate) {
        crearOrdenStep.crearOrdenStep(petId, quantify, shipDate);
    }

    @Then("el código de respuesta es {int}")
    public void elCódigoDeRespuestaEs(int statusCode) {
        crearOrdenStep.validarCodigoRespuesta(statusCode);

    }

    @And("el type es {string}")
    public void elTypeEs(String type) {
        crearOrdenStep.validarStatus(type);

    }

}
