package com.bdd.page.web;

import io.cucumber.java.After;
import net.serenitybdd.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.lang.annotation.Target;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static net.serenitybdd.screenplay.ui.Link.locatedBy;

@DefaultUrl("https://www.demoblaze.com/index.html")


public class PageWeb extends PageObject {

    @FindBy(id = "signin2")
    private WebElement href_singup;


    @FindBy(id = "login2")
    private WebElement href_login;

    @FindBy(id = "nava")
    private WebElement navA;

    @FindBy(xpath = "//div[contains(@class,'modal') and contains(@style,'display: block')]//label[contains(normalize-space(.),'Username:')]/following-sibling::input")
    private WebElement inputUsuario;

    @FindBy(xpath = "//div[contains(@class,'modal') and contains(@style,'display: block')]//label[contains(normalize-space(.),'Password:')]/following-sibling::input")
    private WebElement inputPassword;

    @FindBy(xpath = "//button[text()='Sign up']")
    private WebElement signUpButton;

    @FindBy(xpath = "//button[text()='Log in']")
    private WebElement logInButton;

    @FindBy(xpath = "//a[text()='Add to cart']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//a[text()='Home ']")
    private WebElement homeButton;

    @FindBy(xpath = "//a[text()='Cart']")
    private WebElement cartButton;

    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrderButton;

    @FindBy(xpath = "//button[text()='Purchase']")
    private WebElement purchaseButton;


    @FindBy(xpath = "//h2[text()='Thank you for your purchase!']")
    private WebElement txtCompraExitosa;


    public void usuarioIngresaPagina() {
        System.setProperty("webdriver.chrome.driver", new File("resources/chromedriver.exe").getAbsolutePath());
        setDriver(new ChromeDriver());
        open();
        getDriver().manage().window().maximize();
        waitFor(200).millisecond();
    }

    public void validarCargaPagina() throws InterruptedException {
        waitFor(navA);
        waitFor(1000).millisecond();
    }

    public void usuarioIngresaAOpcionNavBar(String textoHRef) throws InterruptedException {

        switch (textoHRef) {
            case "sign_up":
                waitFor(href_singup); // espera a que esté presente
                href_singup.click();
                break;
            case "log_in":
                waitFor(href_login); // espera a que esté presente
                href_login.click();
                break;
            case "home":
                waitFor(homeButton); // espera a que esté presente
                homeButton.click();
                break;
            default:
                System.out.println("Clic en HRef: " + textoHRef);
        }

    }


    public void ingresarUsuario(String usuario) {
        waitFor(inputUsuario).waitUntilVisible();
        inputUsuario.clear();
        inputUsuario.sendKeys(usuario);
        waitFor(300).millisecond();

    }

    public void ingresarPassword(String password) {
        waitFor(inputPassword).waitUntilVisible();
        inputPassword.clear();
        inputPassword.sendKeys(password);
        waitFor(300).millisecond();
    }

    public void clickBoton(String textoBoton) throws InterruptedException {

        switch (textoBoton) {
            case "sign_up":
                waitFor(signUpButton).waitUntilClickable();
                signUpButton.click();
                waitFor(500).millisecond();
                break;
            case "log_in":
                waitFor(logInButton).waitUntilClickable();
                logInButton.click();
                waitFor(500).millisecond();
                break;
            case "add_to_cart":
                waitFor(addToCartButton).waitUntilClickable();
                addToCartButton.click();
                waitFor(500).millisecond();
                break;
            case "home":
                waitFor(navA).waitUntilClickable();
                navA.click();
                waitFor(500).millisecond();
                break;
            case "cart":
                waitFor(cartButton).waitUntilClickable();
                cartButton.click();
                waitFor(500).millisecond();
                break;
            case "place_order":
                waitFor(placeOrderButton).waitUntilClickable();
                placeOrderButton.click();
                waitFor(500).millisecond();
                break;
            case "purchase":
                waitFor(purchaseButton).waitUntilClickable();
                purchaseButton.click();
                waitFor(500).millisecond();
                break;
            default:
                System.out.println("Clic en boton: " + textoBoton);
        }
    }

    public void validarAlertContieneTexto(String textoEsperado) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());

        Alert alert = getDriver().switchTo().alert();
        String texto = alert.getText();

        if (!texto.toLowerCase().contains(textoEsperado)) {
            throw new AssertionError("El alert no contiene " + textoEsperado + ". Texto real: " + texto);
        } else {
            System.out.println("El alert muestra el texto: " + texto);
        }

        alert.accept();

        waitFor(5000).millisecond();
    }

    public void validarLoginCorrecto() {
        WebElement navUser = getDriver().findElement(By.id("nameofuser"));
        waitFor(navUser).waitUntilVisible();
        String texto = navUser.getText();

        if (!texto.toLowerCase().contains("welcome")) {
            throw new AssertionError("El login no fue exitoso. Texto real: " + texto);
        } else {
            System.out.println("Login exitoso. El nav muestra el texto: " + texto);
        }
    }

    public void seleccionarCategoriaYProducto(String categoria, String producto) throws InterruptedException {
        List<WebElement> categorias = getDriver().findElements(By.cssSelector(".list-group-item"));

        System.out.println("Categorías encontradas:");
        for (WebElement cat : categorias) {
            System.out.println(" - " + cat.getText());
        }

        boolean categoriaEncontrada = false;
        for (WebElement cat : categorias) {
            if (cat.getText().equalsIgnoreCase(categoria)) {
                cat.click();
                categoriaEncontrada = true;
                waitFor(1000).millisecond();
                break;
            }
        }

        if (!categoriaEncontrada) {
            throw new AssertionError("Categoría no encontrada: " + categoria);
        }

        List<WebElement> productos = getDriver().findElements(By.cssSelector(".card-title a"));

        System.out.println("Productos encontrados:");
        for (WebElement prod : productos) {
            System.out.println(" - " + prod.getText());
        }

        boolean productoEncontrado = false;
        for (WebElement prod : productos) {
            if (prod.getText().equalsIgnoreCase(producto)) {
                prod.click();
                productoEncontrado = true;
                waitFor(1000).millisecond();
                break;
            }
        }

        if (!productoEncontrado) {
            throw new AssertionError("Producto no encontrado: " + producto);
        }
    }

    public void regresarPaginaAnterior(int veces) {
        for (int i = 0; i < veces; i++) {
            getDriver().navigate().back();
            waitFor(1000).millisecond();
        }
    }

    public void verificarProductosEnCarrito(List<String> productosEsperados) {
        waitFor(5000).millisecond();
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        // Espera hasta que el tbody tenga al menos una fila cargada
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#tbodyid tr")));

        List<WebElement> filas = getDriver().findElements(By.cssSelector("#tbodyid tr"));

        List<String> productosEnCarrito = new ArrayList<>();
        for (WebElement fila : filas) {
            String titulo = fila.findElements(By.tagName("td")).get(1).getText().trim();
            productosEnCarrito.add(titulo);
        }

        System.out.println("Productos en carrito: " + productosEnCarrito);

        for (String esperado : productosEsperados) {
            if (!productosEnCarrito.stream()
                    .map(String::toLowerCase)
                    .toList()
                    .contains(esperado.toLowerCase().trim())) {
                throw new AssertionError("El producto '" + esperado + "' no está en el carrito.");
            } else {
                System.out.println("Producto verificado en carrito: " + esperado);
            }
        }
    }

    public void ingresaSusDatosParaComprar(String nombre, String apellido, String ciudad, String tarjetacredito, String mes, String ano) {
        WebElement inputNombre = getDriver().findElement(By.id("name"));
        WebElement inputApellido = getDriver().findElement(By.id("country"));
        WebElement inputCiudad = getDriver().findElement(By.id("city"));
        WebElement inputTarjetaCredito = getDriver().findElement(By.id("card"));
        WebElement inputMes = getDriver().findElement(By.id("month"));
        WebElement inputAno = getDriver().findElement(By.id("year"));

        waitFor(inputNombre).waitUntilVisible();
        inputNombre.clear();
        inputNombre.sendKeys(nombre);

        waitFor(inputApellido).waitUntilVisible();
        inputApellido.clear();
        inputApellido.sendKeys(apellido);

        waitFor(inputCiudad).waitUntilVisible();
        inputCiudad.clear();
        inputCiudad.sendKeys(ciudad);

        waitFor(inputTarjetaCredito).waitUntilVisible();
        inputTarjetaCredito.clear();
        inputTarjetaCredito.sendKeys(tarjetacredito);

        waitFor(inputMes).waitUntilVisible();
        inputMes.clear();
        inputMes.sendKeys(mes);

        waitFor(inputAno).waitUntilVisible();
        inputAno.clear();
        inputAno.sendKeys(ano);

    }

    public void validarCompraExitosa() {
        waitFor(txtCompraExitosa).waitUntilVisible();
        String texto = txtCompraExitosa.getText();

        if (!texto.toLowerCase().contains("thank you for your purchase!")) {
            throw new AssertionError("La compra no fue exitosa. Texto real: " + texto);
        } else {
            System.out.println("Compra exitosa. El mensaje muestra el texto: " + texto);
        }
    }

    @After
    public void cerrarNavegador() {
        if (getDriver() != null) {
            getDriver().quit();
        }
    }

}