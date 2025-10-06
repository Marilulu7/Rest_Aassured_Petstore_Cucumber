package com.nttdata.steps;

import com.nttdata.model.Mascota;
import io.restassured.response.Response;

import static net.serenitybdd.rest.RestRequests.given;
import static net.serenitybdd.rest.SerenityRest.lastResponse;
import static org.hamcrest.CoreMatchers.is;
import static  org.hamcrest.MatcherAssert.assertThat;

public class ConsultarOrdenStep {

    private static String URL_BASE = "https://petstore3.swagger.io/api/v3/store/order";
    public Mascota mascota;

    public void consultarOrden (int idOrden) {
        Response response= given()

                .baseUri(URL_BASE)
                .log().all()
                .when()
                .get(String.valueOf(idOrden));
        if (response.statusCode() == 200) {
            mascota = response.as(Mascota.class);
            listarOrden(mascota);
        } else if (response.statusCode() == 404){
            String message = response.toString();
            System.out.println(message);

        }

    }
    public void listarOrden(Mascota mascota){
        System.out.println("@@@@@@@@");
        System.out.println("Id Mascota: " + mascota.getId());
        System.out.println("PetId Mascota: " + mascota.getPetId());
        System.out.println("Cantidad Mascota: " + mascota.getQuantity());
        System.out.println("Fecha ingreso: " + mascota.getShipDate());
        System.out.println("Estatus: " + mascota.getStatus());
        System.out.println("@@@@@@@@");
    }
public void  validarcodigorespuesta(int statusCode){
        assertThat(lastResponse().statusCode(),is(statusCode));
}
}
