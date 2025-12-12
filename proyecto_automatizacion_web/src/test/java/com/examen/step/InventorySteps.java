package com.examen.step;

import com.examen.page.InventoryPage;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InventorySteps {
    private WebDriver driver;

    public InventorySteps(WebDriver driver){
        this.driver = driver;
    }

    public void navegarCategorias(String cat, String subcat){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By categoria = By.xpath("//div[@id='_desktop_top_menu']//a[contains(., '" + cat + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(categoria)).click();

        By subCategoria = By.xpath("//div[@id='_desktop_top_menu']//a[contains(., '" + subcat + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(subCategoria)).click();
    }

    public void agregarAlCarrito(int cantidad) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.productsList));

        driver.findElement(InventoryPage.productsList).click();

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.quantityInput));

        input.clear();
        input.sendKeys(String.valueOf(cantidad));

        wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.addToCartBtn)).click();
    }

    public void validarTituloPopup(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.popupTitle));
        Assert.assertTrue("El título no contiene 'correctamente'", title.getText().contains("correctamente"));
    }

    public void validarMontoCarritoPopup(double precioUnitario, int cantidad){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.popupProductPrice));

        // Lógica para convertir "19,12 PEN" a número
        String textoPrecio = priceElement.getText();
        String precioLimpio = textoPrecio.replace("PEN", "").replace(",", ".").trim();

        double precioReal = Double.parseDouble(precioLimpio);
        double precioEsperado = precioUnitario * cantidad;

        Assert.assertEquals("El cálculo es incorrecto", precioEsperado, precioReal, 0.01);
    }

    public void finalizarCompra(){
        driver.findElement(InventoryPage.popupCheckoutBtn).click();
    }
}
