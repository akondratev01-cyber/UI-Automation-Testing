package ru.skillfactory.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.skillfactory.pages.wikipedia.WikipediaArticlePage;
import ru.skillfactory.pages.wikipedia.WikipediaHomePage;
import ru.skillfactory.pages.wikipedia.WikipediaSavedPage;
import ru.skillfactory.pages.wikipedia.WikipediaSearchPage;

import java.net.URL;

public class WikipediaMobileTest {
    private static final String ARTICLE_TITLE = "Москва";
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private static final String DEVICE_NAME = "Pixel 8";
    private static final String DEVICE_UDID = "emulator-5554";
    private static final String APP_PACKAGE = "org.wikipedia";

    // Appium-драйвер
    private AndroidDriver driver;

    // Page Object мобильного приложения Wikipedia
    private WikipediaHomePage homePage;
    private WikipediaSearchPage searchPage;
    private WikipediaArticlePage articlePage;
    private WikipediaSavedPage savedPage;

    @BeforeMethod
    public void setUp() throws Exception {

        // Настройки Android-эмулятора и приложения Wikipedia
        UiAutomator2Options options = new UiAutomator2Options().setDeviceName(DEVICE_NAME).setUdid(
                DEVICE_UDID).setAppPackage(APP_PACKAGE).setNoReset(true);

        // Создаём новую Appium-сессию
        driver = new AndroidDriver(new URL(APPIUM_SERVER_URL), options);

        // Инициализируем Page Object
        homePage = new WikipediaHomePage(driver);
        searchPage = new WikipediaSearchPage(driver);
        articlePage = new WikipediaArticlePage(driver);
        savedPage = new WikipediaSavedPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private void searchArticle(String title) {
        homePage.openSearch();
        searchPage.openSearchInput();
        searchPage.selectRussianLanguage();
        searchPage.searchFor(title);
    }

    @Test
    public void mob01SearchArticle() throws Exception {

        String searchQuery = ARTICLE_TITLE;

        // Приводим приложение к главной вкладке
        homePage.openHome();

        searchArticle(searchQuery);

        // Проверяем результат поиска
        Assert.assertTrue(searchPage.isArticleDisplayed(searchQuery),
                "Статья '" + searchQuery + "' не найдена в результатах поиска");

        System.out.println("MOB-01: Статья '" + searchQuery + "' найдена");
    }

    @Test
    public void mob02OpenArticle() throws Exception {

        String articleTitle = ARTICLE_TITLE;

        // Начинаем с главной вкладки
        homePage.openHome();

        // Ищем статью на русском языке
        searchArticle(articleTitle);

        // Открываем найденную статью
        searchPage.openArticle(articleTitle);

        // При ошибке сохраняем XML текущего экрана для диагностики
        try {
            Assert.assertTrue(articlePage.isArticleTitleDisplayed(articleTitle),
                    "Не удалось открыть статью '" + articleTitle + "'");
        } catch (org.openqa.selenium.TimeoutException e) {

            System.out.println("=== MOB-02 ARTICLE OPEN DEBUG ===");
            System.out.println(driver.getPageSource());
            System.out.println("=== END MOB-02 DEBUG ===");

            throw e;
        }

        System.out.println("MOB-02: Статья '" + articleTitle + "' успешно открыта");
    }

    @Test
    public void mob03SaveArticle() throws Exception {

        String articleTitle = ARTICLE_TITLE;

        // Приводим приложение к главной вкладке
        homePage.openHome();

        // Проверяем начальное состояние статьи
        savedPage.openSaved();
        savedPage.openAllArticles();

        boolean alreadySaved = savedPage.containsArticle(articleTitle);

        System.out.println("MOB-03: Статья уже сохранена: " + alreadySaved);

        // Возвращаемся на Home
        homePage.openHome();

        // Находим и открываем статью
        searchArticle(articleTitle);
        searchPage.openArticle(articleTitle);

        Assert.assertTrue(articlePage.isArticleTitleDisplayed(articleTitle),
                "Не удалось открыть статью '" + articleTitle + "'");

        // Подготавливаем начальное состояние
        if (alreadySaved) {
            articlePage.removeFromSaved();
            System.out.println("MOB-03: Ранее сохранённая статья удалена");
        }

        // Выполняем проверяемое действие — сохраняем статью
        articlePage.saveArticle();

        // Проверяем результат через список Saved
        homePage.openHome();
        savedPage.openSaved();
        savedPage.openAllArticles();

        Assert.assertTrue(savedPage.isArticleSaved(articleTitle), "Статья '" + articleTitle + "' отсутствует в Saved");

        System.out.println("MOB-03: Статья '" + articleTitle + "' успешно сохранена");
    }
}