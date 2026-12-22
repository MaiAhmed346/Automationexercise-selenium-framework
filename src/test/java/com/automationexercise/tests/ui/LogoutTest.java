package com.automationexercise.tests.ui;

import com.automationexercise.apis.UserManagementAPI;
import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.LogoutPage;
import com.automationexercise.pages.SignUpLoginPage;
import com.automationexercise.pages.components.NavigationBarComponent;
import com.automationexercise.tests.BaseTest;
import com.automationexercise.utils.dataReader.JsonReader;
import com.automationexercise.utils.logs.TimeManager;
import io.qameta.allure.Description;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    String existingEmail;
    @Test
    @Description("Register new account")
    public void registerNewAccount() {
        new UserManagementAPI().createRegisterUserAccount(
                testData.getJsonData("name"),
                existingEmail,
                testData.getJsonData("password"),
                testData.getJsonData("titleFemale"),
                testData.getJsonData("day"),
                testData.getJsonData("month"),
                testData.getJsonData("year"),
                testData.getJsonData("firstName"),
                testData.getJsonData("lastName"),
                testData.getJsonData("companyName"),
                testData.getJsonData("address1"),
                testData.getJsonData("address2"),
                testData.getJsonData("country"),
                testData.getJsonData("state"),
                testData.getJsonData("city"),
                testData.getJsonData("zipcode"),
                testData.getJsonData("phone")
        ).verifyUserIsCreatedSuccessfully();


    }

    @Test(dependsOnMethods = "registerNewAccount")
    @Description("Login to account")
    public void loginToAccount(){

        new SignUpLoginPage(driver).navigate().enterLoginEmail(existingEmail).enterLoginPassword(testData.getJsonData("password")).clickLoginButton()
                .navigationBar.verifyUserLabel(testData.getJsonData("name"));

    }
    @Test(dependsOnMethods = {"loginToAccount","registerNewAccount"})
    @Description("Logout from the account")
    public void logoutTC(){
        new LogoutPage(driver).clickLogout().verifyLogoutRedirect();

    }

    //configuration
    @BeforeClass
    public void preCondition() {

        testData = new JsonReader("register-data");
        productData = new JsonReader("products-data");
        loginData = new JsonReader("login-data");
        existingEmail = testData.getJsonData("email") + TimeManager.getTimeStamp() + "@gmail.com";

        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        driver.browser().closeExtentionTab();
    }
    @AfterClass
    public void tearDown() {
        driver.quitDriver();
    }
}
