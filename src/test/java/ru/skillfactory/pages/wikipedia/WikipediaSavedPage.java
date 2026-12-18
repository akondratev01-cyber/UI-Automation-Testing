package ru.skillfactory.pages.wikipedia;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaSavedPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Нижняя вкладка Saved
    private final By savedTab = AppiumBy.xpath(
            "//android.widget.TextView[@text='Saved']" + "/ancestor::android.view.View[@clickable='true'][1]");

    // Верхняя вкладка All articles
    private final By allArticlesTab = AppiumBy.xpath(
            "//android.widget.TextView[@text='All articles']" + "/ancestor::android.view.View[@clickable='true'][1]");

    public WikipediaSavedPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Открываем раздел Saved
    public void openSaved() {
        wait.until(ExpectedConditions.elementToBeClickable(savedTab)).click();
    }

    // Открываем список всех сохранённых статей
    public void openAllArticles() {
        wait.until(ExpectedConditions.elementToBeClickable(allArticlesTab)).click();
    }

    // Проверяем наличие статьи среди сохранённых
    public boolean isArticleSaved(String articleTitle) {

        By savedArticle = AppiumBy.xpath("//android.widget.TextView[@text='" + articleTitle + "']" +
                "/ancestor::android.view.View[@clickable='true'][1]");

        return wait.until(ExpectedConditions.visibilityOfElementLocated(savedArticle)).isDisplayed();
    }

    // Проверяем, находится ли статья в списке Saved
    // Метод возвращает false, если статья отсутствует
    public boolean containsArticle(String articleTitle) {

        By savedArticle = AppiumBy.xpath("//android.widget.TextView[@text='" + articleTitle + "']" +
                "/ancestor::android.view.View[@clickable='true'][1]");

        return !driver.findElements(savedArticle).isEmpty();
    }
}