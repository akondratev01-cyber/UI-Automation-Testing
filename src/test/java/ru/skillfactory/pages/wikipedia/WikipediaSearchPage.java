package ru.skillfactory.pages.wikipedia;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaSearchPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By searchCard = AppiumBy.id("org.wikipedia:id/search_card");

    private final By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");

    private final By selectedRussian = AppiumBy.xpath("//android.widget.TextView[@text='РУССКИЙ']" +
            "/ancestor::android.widget.LinearLayout[@selected='true'][1]");

    private final By russianLanguage = AppiumBy.xpath("//android.widget.TextView[@text='РУССКИЙ']" +
            "/ancestor::android.widget.LinearLayout[@clickable='true'][1]");

    private final By closePopup = AppiumBy.xpath(
            "//android.view.View[@content-desc='Close']" + "/ancestor::android.view.View[@clickable='true'][1]");

    public WikipediaSearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Открываем поле ввода поискового запроса
    public void openSearchInput() {

        // Закрываем предложение установить виджет, если оно появилось
        if (!driver.findElements(closePopup).isEmpty()) {
            driver.findElement(closePopup).click();
        }

        wait.until(ExpectedConditions.elementToBeClickable(searchCard)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
    }

    // Устанавливаем русский язык поиска
    public void selectRussianLanguage() {

        if (driver.findElements(selectedRussian).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(russianLanguage)).click();
        }

        wait.until(ExpectedConditions.presenceOfElementLocated(selectedRussian));
    }

    // Вводим поисковый запрос
    public void searchFor(String searchQuery) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).sendKeys(searchQuery);
    }

    // Проверяем наличие нужной статьи в результатах
    public boolean isArticleDisplayed(String articleTitle) {

        By searchResult = AppiumBy.xpath("//android.widget.TextView[@text='" + articleTitle + "']" +
                "/ancestor::android.view.View[@clickable='true'][1]");

        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchResult)).isDisplayed();
    }

    // Открываем статью из результатов поиска
    public void openArticle(String articleTitle) {

        By searchResult = AppiumBy.xpath("//android.widget.TextView[@text='" + articleTitle + "']" +
                "/ancestor::android.view.View[@clickable='true'][1]");

        wait.until(ExpectedConditions.elementToBeClickable(searchResult)).click();
    }
}