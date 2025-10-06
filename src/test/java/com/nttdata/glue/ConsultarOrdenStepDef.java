package com.nttdata.glue;

import com.nttdata.steps.ConsultarOrdenStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import net.thucydides.junit.annotations.Concurrent;

public class ConsultarOrdenStepDef {

    @Steps
    ConsultarOrdenStep consultarOrdenStep;

    @Given("estoy en la pagina de mascotas")
    public void estoyEnLaPaginaDeMascotas() {

    }

    @When("hago la consulto de la orden usando el id {int}")
    public void hagoLaConsultoDeLaOrdenUsandoElId(int idOrden) {
        consultarOrdenStep.consultarOrden(idOrden);

    }

    @Then("el código de respuesta debe ser {int}")
    public void elCódigoDeRespuestaDebeSer(int statusCode) {
        consultarOrdenStep.validarcodigorespuesta(statusCode);
    }
}