package com.examen.step;

import com.examen.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginSteps {
    private WebDriver driver;

    public LoginSteps(WebDriver driver){
        this.driver = driver;
    }

    public void login(String user, String password){
        driver.findElement(LoginPage.signInBtn).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.loginBtn));
        driver.findElement(LoginPage.emailInput).sendKeys(user);
        driver.findElement(LoginPage.passInput).sendKeys(password);
        driver.findElement(LoginPage.loginBtn).click();
    }
}