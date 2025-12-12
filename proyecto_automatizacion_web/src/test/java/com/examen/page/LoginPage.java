package com.examen.page;

import org.openqa.selenium.By;

public class LoginPage {
    // Selectores obtenidos inspeccionando la web de las capturas
    public static By signInBtn = By.xpath("//div[@class='user-info']//a");
    public static By emailInput = By.id("field-email");
    public static By passInput = By.id("field-password");
    public static By loginBtn = By.id("submit-login");
}
