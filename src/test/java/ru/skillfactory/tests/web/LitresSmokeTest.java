package ru.skillfactory.tests.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.skillfactory.pages.litres.LitresBookDetailsPage;
import ru.skillfactory.pages.litres.LitresHomePage;
import ru.skillfactory.pages.litres.LitresSearchResultsPage;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class LitresSmokeTest {
    // Тестовые данные
    private static final String BASE_URL = "https://www.litres.ru/";
    private static final String BOOK_TITLE = "Дюна";
    private static final String BOOK_AUTHOR = "Фрэнк Герберт";
    private static final String BOOK_URL = "https://www.litres.ru/book/frenk-gerbert/duna-55339991/";
    private static final String SITE_NAME = "Литрес";
    private static final String SITE_DOMAIN = "litres.ru";

    // WebDriver и Page Object
    private WebDriver driver;
    private LitresHomePage homePage;
    private LitresSearchResultsPage resultsPage;
    private LitresBookDetailsPage detailsPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();

        homePage = new LitresHomePage(driver);
        resultsPage = new LitresSearchResultsPage(driver);
        detailsPage = new LitresBookDetailsPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private String getQueryParameter(String url, String parameterName) {

        String query = URI.create(url).getRawQuery();

        if (query == null) {
            return null;
        }

        for (String parameter : query.split("&")) {
            String[] parts = parameter.split("=", 2);

            if (parts[0].equals(parameterName)) {
                return parts.length > 1 ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8) : "";
            }
        }

        return null;
    }

    @Test
    public void shouldOpenLitresHomePage() {

        driver.get(BASE_URL);

        String actualTitle = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();

        System.out.println("Page title: " + actualTitle);
        System.out.println("Current URL: " + currentUrl);

        Assert.assertEquals(URI.create(currentUrl).getHost(), "www." + SITE_DOMAIN,
                "Открыт неверный домен сайта " + SITE_NAME);

        Assert.assertFalse(actualTitle.isBlank(), "Заголовок страницы пустой");
    }

    @Test
    public void shouldOpenDuneBookPage() {

        driver.get(BOOK_URL);

        String actualTitle = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();

        System.out.println("Book page title: " + actualTitle);
        System.out.println("Book page URL: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("/book/frenk-gerbert/duna-"),
                "Не удалось открыть карточку книги " + BOOK_TITLE);

        Assert.assertTrue(actualTitle.contains(BOOK_TITLE), "Заголовок страницы не содержит название книги");
    }

    @Test
    public void shouldSearchDuneBook() {

        homePage.open();
        homePage.searchBook(BOOK_TITLE);

        Assert.assertTrue(resultsPage.isBookPresent(BOOK_TITLE),
                "Книга «" + BOOK_TITLE + "» не найдена в результатах поиска");
        String currentUrl = driver.getCurrentUrl();
        String actualTitle = driver.getTitle();

        System.out.println("Search URL: " + currentUrl);
        System.out.println("Search page title: " + actualTitle);

        Assert.assertTrue(currentUrl.contains("/search/"), "Не удалось перейти на страницу результатов поиска");

        String searchQuery = getQueryParameter(currentUrl, "q");

        Assert.assertEquals(searchQuery, BOOK_TITLE, "Поисковый запрос в URL не совпадает с ожидаемым");
    }

    @Test
    public void shouldDisplayCorrectBookAuthor() {

        homePage.open();

        homePage.searchBook(BOOK_TITLE);

        Assert.assertTrue(resultsPage.hasBookWithAuthor(BOOK_TITLE, BOOK_AUTHOR),
                "В результатах поиска не найдена книга «" + BOOK_TITLE + "» с автором " + BOOK_AUTHOR);
    }

    @Test
    public void shouldOpenBookDetailsFromSearch() {

        homePage.open();

        homePage.searchBook(BOOK_TITLE);

        Assert.assertTrue(resultsPage.hasBookWithAuthor(BOOK_TITLE, BOOK_AUTHOR),
                "Книга «" + BOOK_TITLE + "» с автором " + BOOK_AUTHOR + " не найдена");

        resultsPage.openBook(BOOK_TITLE);

        Assert.assertEquals(detailsPage.getBookTitle(), BOOK_TITLE, "Название книги не совпадает");

        Assert.assertEquals(detailsPage.getBookAuthor(), BOOK_AUTHOR, "Автор книги не совпадает");
    }

    @Test
    public void shouldFilterBooksByTextFormat() {

        homePage.open();

        homePage.searchBook(BOOK_TITLE);

        resultsPage.selectTextFormat();

        Assert.assertTrue(resultsPage.isTextFormatSelected(), "Фильтр «Текст» не установлен");

        String selectedFormat = getQueryParameter(driver.getCurrentUrl(), "art_types");

        Assert.assertEquals(selectedFormat, "text_book", "Параметр текстового формата в URL не совпадает с ожидаемым");
    }
}