package com.matific.store.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.matific.store.utils.Utils;

public class LandingPage {

    private AndroidDriver driver;
    private Utils utils;

    @FindBy(id = "com.androidsample.generalstore:id/nameField")
    private WebElement nameField;

    @FindBy(id = "com.androidsample.generalstore:id/radioMale")
    private WebElement maleRadioBtn;

    @FindBy(id = "com.androidsample.generalstore:id/radioFemale")
    private WebElement femaleRadioBtn;

    @FindBy(id = "com.androidsample.generalstore:id/spinnerCountry")
    private WebElement countryDropdown;

    @FindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    private WebElement letsShopBtn;

    public LandingPage(AndroidDriver driver) {
        this.driver = driver;
        this.utils = new Utils(driver);
        PageFactory.initElements(driver, this);

        utils.waitForVisibility(nameField, 10);
    }

    public void enterName(String name) {
        utils.waitForVisibility(nameField, 5);
        nameField.clear();
        nameField.sendKeys(name);
        utils.hideKeyboard();
    }

    public void selectGender(String gender) {
        if ("Male".equalsIgnoreCase(gender)) {
            utils.waitForClickable(maleRadioBtn, 5);
            maleRadioBtn.click();
        } else {
            utils.waitForClickable(femaleRadioBtn, 5);
            femaleRadioBtn.click();
        }
    }

    public void selectCountry(String country) {
        utils.waitForClickable(countryDropdown, 5);
        countryDropdown.click();

        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"" + country + "\"))"))
                .click();
    }

    public void clickLetsShop() {
        utils.waitForClickable(letsShopBtn, 5);
        letsShopBtn.click();
    }
}
