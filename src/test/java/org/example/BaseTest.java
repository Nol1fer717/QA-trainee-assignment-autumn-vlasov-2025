package org.example;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

/**
 * Базовый класс для всех тестов
 * Управляет жизненным циклом браузера
 */
public abstract class BaseTest {
    protected static Playwright playwright;
    protected static Browser browser;
    protected BrowserContext context;
    protected Page page;

    // URL приложения
    protected static final String BASE_URL = "https://avito-tech-internship-psi.vercel.app";
    protected static final String TASKS_URL = BASE_URL + "/issues";
    protected static final String PROJECTS_URL = BASE_URL + "/boards";

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false) // Измените на true для CI/CD
                .setSlowMo(100)); // Замедление для наглядности
    }

    @BeforeEach
    void createContextAndPage() {
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1920, 1080));
        page = context.newPage();
        page.setDefaultTimeout(15000); // 15 секунд таймаут
    }

    @AfterEach
    void closeContext() {
        if (context != null) {
            context.close();
        }
    }

    @AfterAll
    static void closeBrowser() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    // Вспомогательные методы
    protected void navigateToHome() {
        page.navigate(BASE_URL);
        page.waitForLoadState();
    }

    protected void navigateToIssuesPage() {
        page.navigate(TASKS_URL);
        page.waitForLoadState();
    }

    protected void navigateToProjectsPage() {
        page.navigate(PROJECTS_URL);
        page.waitForLoadState();
    }
}
