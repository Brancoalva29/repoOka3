package com.bdd.steps.http;

import com.bdd.page.web.PageWeb;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.*;

import java.util.List;

import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;


public class StepsWEB {
    private PageWeb pageWeb = new PageWeb();

    @After
    public void cerrarDriver() {
        if (getDriver() != null) {
            getDriver().quit(); // cierra todas las ventanas y termina el proceso
        }
    }

    @Given("el usuario ingresa a la pagina")
    public void usuarioIngresaPagina() {
        pageWeb.usuarioIngresaPagina();
    }


    @And("usuario ingresa a opcion del navbar {string}")
    public void usuarioIngresaAOpcionNavBar(String Texto_HRef) throws InterruptedException {
        pageWeb.usuarioIngresaAOpcionNavBar(Texto_HRef);
    }

    @And("valido que la pagina se haya cargado correctamente")
    public void validoCargaPagina() throws InterruptedException {
        pageWeb.validarCargaPagina();

    }

    @And("usuario ingresa su {string} y {string}")
    public void usuarioIngresaSuY(String usuario, String password) {
        pageWeb.ingresarUsuario(usuario);
        pageWeb.ingresarPassword(password);
    }

    @When("el usuario da click en el boton de {string}")
    public void usuarioDaClickEnElBotonDeSignUp(String textoBoton) throws InterruptedException {
        pageWeb.clickBoton(textoBoton);
    }


    @Then("valido la respuesta del alert {string}")
    public void validoRespuestaDelAlert(String textoEsperado) throws InterruptedException {
        pageWeb.validarAlertContieneTexto(textoEsperado);
    }
    @Then("valido el login correcto")
    public void validoLoginCorrecto() throws InterruptedException {
        pageWeb.validarLoginCorrecto();
    }

    @And ("el usuario elige la categoria {string} y el producto {string}")
    public void elUsuarioEligeLaCategoriaYElProducto(String categoria, String producto) throws InterruptedException {
        pageWeb.seleccionarCategoriaYProducto(categoria, producto);
    }

    @And("usuario regresa a la pagina principal")
    public void usuarioRegresaALaPaginaPrincipal() throws InterruptedException {
        pageWeb.regresarPaginaAnterior(2);
    }

    @Then("los siguientes productos deberian estar en el carrito:")
    public void verificarProductosEnCarrito(DataTable dataTable) {
        List<String> productosEsperados = dataTable.asList();
        pageWeb.verificarProductosEnCarrito(productosEsperados);
    }

    @And ("ingresa su {string} {string} {string} {string} {string} {string}")
    public void ingresaSusDatosParaComprar(String nombre, String apellido, String ciudad , String tarjetacredito, String mes, String ano) throws InterruptedException {
         pageWeb.ingresaSusDatosParaComprar(nombre, apellido, ciudad, tarjetacredito, mes, ano);
    }

    @Then("valido el modal compra exitosa")
    public void validoElModalCompraExitosa() throws InterruptedException {
        pageWeb.validarCompraExitosa();
    }



}
