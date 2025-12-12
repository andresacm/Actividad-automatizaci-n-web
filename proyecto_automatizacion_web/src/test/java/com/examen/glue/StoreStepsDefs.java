package com.examen.glue;

import com.examen.step.CartSteps;
import com.examen.step.InventorySteps;
import com.examen.step.LoginSteps;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class StoreStepsDefs {
    private WebDriver driver;
    private LoginSteps loginSteps;
    private InventorySteps inventorySteps;
    private CartSteps cartSteps;

    @Before
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Dado("que estoy en la página de la tienda")
    public void queEstoyEnLaPaginaDeLaTienda() {
        driver.get("https://qalab.bensg.com/store");
        loginSteps = new LoginSteps(driver);
        inventorySteps = new InventorySteps(driver);
        cartSteps = new CartSteps(driver);
    }

    @Y("me logueo con mi usuario {string} y clave {string}")
    public void meLogueo(String user, String pass) {
        loginSteps.login(user, pass);
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoCategoria(String cat, String subcat) {
        inventorySteps.navegarCategorias(cat, subcat);
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoProductos(int cant) {
        inventorySteps.agregarAlCarrito(cant);
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoConfirmacion() {
        inventorySteps.validarTituloPopup();
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoCalculoPopup() {
        // Usamos precio fijo 19.12 según examen
        inventorySteps.validarMontoCarritoPopup(19.12, 2);
    }

    @Cuando("finalizo la compra")
    public void finalizoCompra() {
        inventorySteps.finalizarCompra();
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void validoTituloCarrito() {
        cartSteps.validarTituloCarrito();
    }

    @Y("vuelvo a validar el calculo de precios en el carrito")
    public void validoCalculoCarrito() {
        cartSteps.validarCalculoFinal(19.12, 2);
    }

    @After
    public void tearDown(){
        if(driver != null) driver.quit();
    }
}
