package ru.skillfactory.pages.wikipedia;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaArticlePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By articleToolbar =
            AppiumBy.id("org.wikipedia:id/page_toolbar");

    public WikipediaArticlePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Проверяем заголовок открытой статьи
    public boolean isArticleTitleDisplayed(String articleTitle) {

        // Ожидаем открытия экрана статьи
        wait.until(ExpectedConditions.visibilityOfElementLocated(articleToolbar));

        // Ищем заголовок внутри WebView
        By articleTitleLocator = AppiumBy.xpath(
                "//android.webkit.WebView//android.view.View[@text='" + articleTitle + "']");

        return wait.until(ExpectedConditions.visibilityOfElementLocated(articleTitleLocator)).isDisplayed();
    }

    // Сохраняем открытую статью
    public void saveArticle() {

        By saveButton = AppiumBy.id("org.wikipedia:id/page_save");

        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    // Удаляем ранее сохранённую статью
    public void removeFromSaved() {

        // Открываем меню сохранённой статьи
        By saveButton = AppiumBy.id("org.wikipedia:id/page_save");

        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();

        // Выбираем удаление из Saved
        By removeButton = AppiumBy.xpath("//*[@text='Remove from Saved']");

        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
    }
}