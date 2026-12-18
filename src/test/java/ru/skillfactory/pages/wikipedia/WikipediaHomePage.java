package ru.skillfactory.pages.wikipedia;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaHomePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");

    private final By navigateUp = AppiumBy.xpath("//android.widget.ImageButton[@content-desc='Navigate up']");

    private final By selectedHomeTab = AppiumBy.xpath(
            "//android.widget.TextView[@text='Home']" + "/ancestor::android.view.View[@selected='true'][1]");

    private final By homeTab = AppiumBy.xpath(
            "//android.widget.TextView[@text='Home']" + "/ancestor::android.view.View[@clickable='true'][1]");

    private final By searchTab = AppiumBy.xpath(
            "//android.widget.TextView[@text='Search']" + "/ancestor::android.view.View[@clickable='true'][1]");

    public WikipediaHomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Возвращаемся на главную вкладку
    public void openHome() {

        // Если открыта статья Wikipedia, выходим из неё
        By articleToolbar = AppiumBy.id("org.wikipedia:id/page_toolbar");

        if (!driver.findElements(articleToolbar).isEmpty()) {

            By articleBackButton = AppiumBy.accessibilityId("Navigate up");

            wait.until(ExpectedConditions.elementToBeClickable(articleBackButton)).click();

            wait.until(ExpectedConditions.invisibilityOfElementLocated(articleToolbar));
        }

        // Если открыт экран ввода поиска, выходим из него
        if (!driver.findElements(searchInput).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(navigateUp)).click();
        }

        // Если Home не выбрана, открываем её
        if (driver.findElements(selectedHomeTab).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(homeTab)).click();
        }
    }

    // Открываем вкладку Search
    public void openSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchTab)).click();
    }
}