package ru.skillfactory.pages.litres;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LitresBookDetailsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By bookTitle =
            By.cssSelector("[data-testid='book__name--wrapper'] h1[itemprop='name']");

    private final By bookAuthor =
            By.cssSelector("[data-testid='art__author--details'] " +
                    "[data-testid='art__personName--link']");

    public LitresBookDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getBookTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(bookTitle)
        ).getText();
    }

    public String getBookAuthor() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(bookAuthor)
        ).getText();
    }
}