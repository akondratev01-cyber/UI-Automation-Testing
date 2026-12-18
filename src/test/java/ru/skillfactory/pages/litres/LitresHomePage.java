package ru.skillfactory.pages.litres;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LitresHomePage {

    private static final String BASE_URL = "https://www.litres.ru/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.cssSelector("[data-testid='search__input']");

    private final By searchButton = By.cssSelector("[data-testid='search__button']");

    public LitresHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public void searchBook(String title) {

        WebElement input = wait.until(
                ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(searchInput)));

        input.clear();
        input.sendKeys(title);

        WebElement button = wait.until(
                ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(searchButton)));

        button.click();

        wait.until(ExpectedConditions.urlContains("/search/"));
    }
}