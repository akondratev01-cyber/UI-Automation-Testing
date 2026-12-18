package ru.skillfactory.pages.litres;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class LitresSearchResultsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By bookTitles = By.cssSelector("[data-testid='art__title']");

    public LitresSearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isBookPresent(String title) {

        List<WebElement> books = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bookTitles));

        return books.stream().anyMatch(book -> book.getText().equalsIgnoreCase(title));
    }

    public boolean hasBookWithAuthor(String title, String author) {

        By bookInfo = By.cssSelector(
                "div:has(> [data-testid='art__title']):has(> [data-testid='art__authorName--link'])"
        );

        try {
            return wait.until(driver -> {

                List<WebElement> books = driver.findElements(bookInfo);

                for (WebElement book : books) {
                    try {
                        List<WebElement> titles = book.findElements(By.cssSelector("[data-testid='art__title']"));

                        List<WebElement> authors = book.findElements(
                                By.cssSelector("[data-testid='art__authorName--link']"));

                        boolean titleMatches = titles.stream().anyMatch(
                                t -> t.getText().trim().equalsIgnoreCase(title));

                        boolean authorMatches = authors.stream().anyMatch(
                                a -> a.getText().trim().equalsIgnoreCase(author));

                        if (titleMatches && authorMatches) {
                            return true;
                        }

                    } catch (org.openqa.selenium.StaleElementReferenceException e) {
                        // Карточка обновилась — повторяем проверку
                        return false;
                    }
                }

                return false;
            });

        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public void openBook(String title) {

        Set<String> oldWindows = driver.getWindowHandles();

        List<WebElement> books = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bookTitles));

        WebElement bookLink = books.stream().filter(
                book -> book.getText().equalsIgnoreCase(title)).findFirst().orElseThrow(
                () -> new IllegalStateException("Книга не найдена: " + title));

        bookLink.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(oldWindows.size() + 1));

        for (String window : driver.getWindowHandles()) {
            if (!oldWindows.contains(window)) {
                driver.switchTo().window(window);
                break;
            }
        }

        wait.until(ExpectedConditions.urlContains("/book/"));
    }

    public void selectTextFormat() {

        By textCheckbox = By.id("art_types-text_book");

        By textLabel = By.cssSelector("label[for='art_types-text_book']");

        WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(textCheckbox));

        if (!checkbox.isSelected()) {

            WebElement label = wait.until(ExpectedConditions.elementToBeClickable(textLabel));

            label.click();
        }

        wait.until(ExpectedConditions.urlContains("art_types=text_book"));
    }

    public boolean isTextFormatSelected() {

        return driver.findElement(By.id("art_types-text_book")).isSelected();
    }
}