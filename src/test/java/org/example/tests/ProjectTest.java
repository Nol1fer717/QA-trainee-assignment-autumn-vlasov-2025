package org.example.tests;

import org.example.BaseTest;
import org.example.pages.ProjectPage;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для страницы проектов
 */
public class ProjectTest extends BaseTest {

    private ProjectPage projectPage;

    @BeforeEach
    void setUp() {
        navigateToHome();
        projectPage = new ProjectPage(page);
    }

    @Test
    void testNavigateToBoardFromProjects() {
        projectPage.navigateToProjects();
        projectPage.waitForProjectsToLoad();

        assertTrue(projectPage.isOnProjectsPage(), "Должна быть страница проектов");
        assertTrue(projectPage.isProjectVisible("Рефакторинг API"), "Проект должен быть виден");

        projectPage.goToBoardByIndex(2);
        projectPage.waitForBoardToLoad();

        assertTrue(projectPage.getPageUrl().contains("/board/"), "URL должен содержать /board/");
        assertTrue(projectPage.getTaskCount() > 0, "Должны быть задачи на доске");
    }

    @Test
    @Disabled("BUG-001: 404 при прямом переходе")
    void testRefreshBoardPage() {
        projectPage.navigateToProjects();
        projectPage.waitForProjectsToLoad();
        projectPage.goToBoardByIndex(0);
        projectPage.waitForBoardToLoad();

        String boardUrl = projectPage.getPageUrl();
        assertTrue(boardUrl.contains("/board/"), "Должны быть на доске");

        page.reload();
        page.waitForTimeout(2000);

        if (page.content().contains("404")) {
            page.screenshot(new com.microsoft.playwright.Page.ScreenshotOptions().setPath(java.nio.file.Paths.get("screenshots/bug-001-board-refresh-404.png")));
        }

        assertFalse(page.content().contains("404"), "Не должно быть ошибки 404");
        assertTrue(page.url().contains("/board/"), "Должны остаться на доске");
    }

    @Test
    @Disabled("BUG-001: 404 при прямом переходе")
    void testDirectBoardUrl() {
        page.navigate(BASE_URL + "/board/3");
        page.waitForTimeout(2000);

        if (page.content().contains("404")) {
            page.screenshot(new com.microsoft.playwright.Page.ScreenshotOptions().setPath(java.nio.file.Paths.get("screenshots/bug-002-board-direct-404.png")));
        }

        assertFalse(page.content().contains("404"), "Не должно быть ошибки 404");
        assertTrue(page.url().contains("/board/"), "Должна открыться доска");
    }
}
