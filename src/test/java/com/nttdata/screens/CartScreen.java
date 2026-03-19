package com.nttdata.screens;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartScreen {

    private AndroidDriver<AndroidElement> driver;

    private By cartBadge = By.xpath("//android.widget.RelativeLayout[@content-desc='View cart']//android.widget.TextView");

    public CartScreen(AndroidDriver<AndroidElement> driver) {
        this.driver = driver;
    }

    public int getCartBadgeCount() {
        try {
            new WebDriverWait(driver, 10)
                    .until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            String text = driver.findElement(cartBadge).getText().trim();
            return text.isEmpty() ? 0 : Integer.parseInt(text);
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean validateCartBadge(int expected) {
        int actual = getCartBadgeCount();
        System.out.println("Cart badge esperado: " + expected + " | actual: " + actual);
        return actual == expected;
    }
}