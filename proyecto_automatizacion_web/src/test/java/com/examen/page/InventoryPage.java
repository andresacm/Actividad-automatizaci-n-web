package com.examen.page;

import org.openqa.selenium.By;

public class InventoryPage {
    public static By productsList = By.xpath("//section[@id='products']//article[1]//h3/a");

    // Detalle del producto
    public static By quantityInput = By.id("quantity_wanted");
    public static By addToCartBtn = By.cssSelector("button.add-to-cart");

    // Popup Carrito
    public static By popupTitle = By.id("myModalLabel");
    public static By popupProductPrice = By.cssSelector(".product-total .value");
    public static By popupCheckoutBtn = By.cssSelector("div.cart-content-btn a.btn-primary");
}