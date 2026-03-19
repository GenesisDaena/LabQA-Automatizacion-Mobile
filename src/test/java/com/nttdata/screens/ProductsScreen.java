package com.nttdata.screens;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.MobileBy;

import java.util.ArrayList;
import java.util.List;

public class ProductsScreen {

    private AndroidDriver<AndroidElement> driver;

    private By productsTitle = By.id("com.saucelabs.mydemoapp.android:id/productTV");
    private By productItems = By.id("com.saucelabs.mydemoapp.android:id/titleTV");

    public ProductsScreen(AndroidDriver<AndroidElement> driver) {
        this.driver = driver;
    }

    public boolean isProductsScreenLoaded() {
        try {
            new WebDriverWait(driver, 20)
                    .until(ExpectedConditions.visibilityOfElementLocated(productsTitle));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areProductsVisible() {
        try {
            new WebDriverWait(driver, 20)
                    .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productItems));
            return driver.findElements(productItems).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void tapOnProduct(String productName) {
        // Este comando de Android busca el elemento y hace scroll hasta él automáticamente
        String scrollExpression = "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().description(\"" + productName + "\"))";

        driver.findElement(MobileBy.AndroidUIAutomator(scrollExpression)).click();
    }

}