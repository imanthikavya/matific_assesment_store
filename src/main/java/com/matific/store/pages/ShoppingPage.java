package com.matific.store.pages;

import com.matific.store.utils.Utils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShoppingPage {

    private AndroidDriver driver;
    private WebDriverWait wait;
    private Utils utils;

    public ShoppingPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.utils = new Utils(driver);
    }

    private String addToCartButtonId = "com.androidsample.generalstore:id/productAddCart";
    private String productNameId = "com.androidsample.generalstore:id/productName";
    private String backButtonId = "com.androidsample.generalstore:id/appbar_btn_back";
    private String cartButtonId = "com.androidsample.generalstore:id/appbar_btn_cart";
    private String cartRecyclerView = "com.androidsample.generalstore:id/rvCartProductList";


    public void addProductToCart(String productName) {
        utils.scrollToText(productName);

        WebElement productElement = driver.findElement(AppiumBy.xpath(
                "//android.widget.TextView[@resource-id='" + productNameId + "' and @text='" + productName + "']/.."));

        WebElement addCartBtn = productElement.findElement(AppiumBy.id(addToCartButtonId));
        utils.waitForClickable(addCartBtn, 10);
        addCartBtn.click();
    }

    public void clickCartButton() {
        WebElement cartButton = driver.findElement(AppiumBy.id(cartButtonId));
        utils.waitForClickable(cartButton, 10);
        cartButton.click();

        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.id(cartRecyclerView)));
    }

    public void clickBackButton() {
        WebElement backBtn = driver.findElement(AppiumBy.id(backButtonId));
        utils.waitForClickable(backBtn, 10);
        backBtn.click();
    }

    public boolean isProductInCart(String productName) {
        WebElement cartRecycler = wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.id(cartRecyclerView)));

        for (WebElement product : cartRecycler
                .findElements(AppiumBy.id(productNameId))) {
            if (product.getText().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}
