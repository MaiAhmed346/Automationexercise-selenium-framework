package com.automationexercise.pages;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LogoutPage {
    private GUIDriver driver;

    public LogoutPage(GUIDriver driver) {
        this.driver = driver;
    }

    // variables
    private final String expectedLoginUrl = PropertyReader.getProperty("baseUrlWeb") + "/login";

    // locators
    private final By logoutButton = By.cssSelector("a[href='/logout']");
    private final By loginHeader = By.xpath("//h2[.='Login to your account']");

    // actions
    @Step("Click on Logout Button")
    public LogoutPage clickLogout() {
        driver.element().click(logoutButton);
        return this;
    }

    // validations
    @Step("Verify User is Redirected to Login Page After Logout")
    public LogoutPage verifyLogoutRedirect() {
        String actualUrl = driver.browser().getCurrentUrl();
        driver.validation().Equals(actualUrl, expectedLoginUrl, "URL did not redirect to /login after logout");

        String actualHeader = driver.element().getText(loginHeader);
        driver.validation().Equals(actualHeader, "Login to your account", "Login header is not displayed after logout");
        return this;
    }
}
