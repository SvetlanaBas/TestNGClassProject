package com.automation.test;

import com.automation.pages.*;
import com.automation.utils.DriverUtils;
import com.automation.utils.PropertyReaderUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
    LoginPage loginPage;
    HomePage homePage;
    ProductDetailPage productDetailPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;
    ReviewPage reviewPage;
    OrderConfirmationPage orderConfirmationPage;
    PropertyReaderUtils propertyReaderUtils;


    @BeforeMethod
    public void setUp() {
        DriverUtils.createDriver();
        loginPage = new LoginPage();
        homePage = new HomePage();
        productDetailPage = new ProductDetailPage();
        cartPage= new CartPage();
        checkoutPage = new CheckoutPage();
        reviewPage = new ReviewPage();
        orderConfirmationPage = new OrderConfirmationPage();
    }

    @AfterMethod
    public void cleanUp() {
//        driver.quit();
    }

}
