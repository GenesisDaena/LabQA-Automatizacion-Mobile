package com.nttdata.screens;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.MobileBy;

public class ProductDetailScreen {

    private AndroidDriver<AndroidElement> driver;

    private By addToCartButton = By.id("com.saucelabs.mydemoapp.android:id/cartBt");
    private By counterPlusButton = By.id("com.saucelabs.mydemoapp.android:id/plusIV");
    private By cartBadge = By.xpath("//android.widget.RelativeLayout[@content-desc='View cart']//android.widget.TextView");
    public ProductDetailScreen(AndroidDriver<AndroidElement> driver) {
        this.driver = driver;
    }

    public void addToCart(int units) {
        WebDriverWait wait = new WebDriverWait(driver, 15);

        // Hacemos scroll hasta el botón de "Agregar al Carrito" para asegurar que toda la zona inferior sea visible
        driver.findElement(MobileBy.AndroidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/cartBt\"))"
        ));

        if (units > 1) {
            for (int i = 1; i < units; i++) {
                wait.until(ExpectedConditions.elementToBeClickable(counterPlusButton));
                driver.findElement(counterPlusButton).click();
            }
        }
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        driver.findElement(addToCartButton).click();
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
}