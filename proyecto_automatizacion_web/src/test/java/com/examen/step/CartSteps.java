package com.examen.step;

import com.examen.page.CartPage;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartSteps {
    private WebDriver driver;

    public CartSteps(WebDriver driver){
        this.driver = driver;
    }

    public void validarTituloCarrito(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(CartPage.cartTitle)).getText();
        Assert.assertEquals("El título no coincide", "CARRITO", titulo);
    }

    public void validarCalculoFinal(double precioUnitario, int cantidad){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String textoTotal = wait.until(ExpectedConditions.visibilityOfElementLocated(CartPage.cartTotalPrice)).getText();

        String precioLimpio = textoTotal.replace("PEN", "").replace(",", ".").trim();
        double totalReal = Double.parseDouble(precioLimpio);
        double totalEsperado = precioUnitario * cantidad;

        Assert.assertEquals("El total final no coincide", totalEsperado, totalReal, 0.01);
    }
}
