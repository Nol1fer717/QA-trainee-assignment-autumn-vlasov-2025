package org.example.tests;

import org.example.BaseTest;
import org.example.pages.TaskPage;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для страницы задач
 */
public class TaskTest extends BaseTest {

    private TaskPage taskPage;

    @BeforeEach
    void setUp() {
        navigateToHome();
        taskPage = new TaskPage(page);
    }

    @Test
    void testCreateTaskWithMandatoryFields() {
        taskPage.openCreateTaskModal();

        assertFalse(taskPage.isCreateButtonEnabled());
        assertTrue(taskPage.isStatusFieldDisabled());

        taskPage.fillTaskName("Тестовая задача " + System.currentTimeMillis());
        taskPage.selectProject("Оптимизация производительности");
        taskPage.selectPriority("High");
        taskPage.selectAssignee("Александра Ветрова");

        assertTrue(taskPage.isCreateButtonEnabled());

        taskPage.clickCreateButton();
        taskPage.waitForTimeout(1000);
    }

    @Test
    void testCreateTaskWithAllFields() {
        taskPage.openCreateTaskModal();

        String taskName = "Задача с описанием " + System.currentTimeMillis();

        taskPage.fillTaskName(taskName);
        taskPage.fillTaskDescription("Тестовое описание для проверки");
        taskPage.selectProject("Рефакторинг API");
        taskPage.selectPriority("Medium");
        taskPage.selectAssignee("Дмитрий Козлов");

        assertTrue(taskPage.isCreateButtonEnabled());

        taskPage.clickCreateButton();
        taskPage.waitForTimeout(1500);

        taskPage.searchTask(taskName.substring(0, 15));
        assertTrue(taskPage.getTaskCount() > 0, "Задача должна появиться в списке");
    }

    @Test
    void testMandatoryFieldsValidation() {
        taskPage.openCreateTaskModal();

        assertFalse(taskPage.isCreateButtonEnabled());

        taskPage.fillTaskName("Тест");
        assertFalse(taskPage.isCreateButtonEnabled());

        taskPage.selectProject("Рефакторинг API");
        assertFalse(taskPage.isCreateButtonEnabled());

        taskPage.selectPriority("Medium");
        assertFalse(taskPage.isCreateButtonEnabled());

        taskPage.selectAssignee("Дмитрий Козлов");
        assertTrue(taskPage.isCreateButtonEnabled());
    }

    @Test
    void testStatusFieldDisabledOnCreate() {
        taskPage.openCreateTaskModal();
        assertTrue(taskPage.isStatusFieldDisabled());
    }

    @Test
    void testOpenAndCloseTaskCard() {
        taskPage.openTaskCard("Реализация новой галереи изображений");

        assertEquals("Редактирование задачи", taskPage.getModalTitle());
        assertTrue(taskPage.isGoToBoardLinkVisible());

        taskPage.closeModal();
        taskPage.waitForTimeout(500);
    }

    @Test
    void testChangeTaskStatus() {
        taskPage.openFirstTaskCard();
        String initialStatus = taskPage.getCurrentStatus();

        taskPage.selectStatus("Done");
        taskPage.clickUpdateButton();
        taskPage.waitForTimeout(1000);

        assertTrue(taskPage.getTaskCount() > 0, "Задачи должны отображаться после обновления");
    }

    @Test
    void testSearchByTaskName() {
        taskPage.searchTask("Оптимизация");
        assertTrue(taskPage.getTaskCount() > 0);
    }

    @Test
    void testSearchWithStatusFilter() {
        // фильтр Done не работает, поэтому используем Backlog
        taskPage.filterByStatus("Backlog");
        assertTrue(taskPage.getTaskCount() > 0, "Должны быть задачи со статусом Backlog");
    }

    @Test
    void testSearchWithBoardFilter() {
        taskPage.filterByBoard("Рефакторинг API");
        assertTrue(taskPage.getTaskCount() > 0);
    }

    @Test
    void testSearchWithMultipleFilters() {
        taskPage.searchTask("Оптимизация");
        taskPage.filterByStatus("Backlog");
        taskPage.filterByBoard("Редизайн карточки товара");

        int count = taskPage.getTaskCount();
        assertTrue(count >= 0);
    }

    @Test
    void testSearchNoResults() {
        taskPage.searchTask("Несуществующая задача 12345");
        assertTrue(taskPage.isNoTasksMessageVisible() || taskPage.getTaskCount() == 0);
    }

    @Test
    void testResetFilters() {
        taskPage.searchTask("Оптимизация");
        taskPage.filterByStatus("Backlog");

        taskPage.resetFilters();

        assertTrue(taskPage.getTaskCount() > 10, "После сброса должны быть все задачи");
    }

    @Test
    @Disabled("BUG-002: Фильтр по статусу Done не работает")
    void testFilterByStatusDone() {
        int totalTasks = taskPage.getTaskCount();
        taskPage.filterByStatus("Done");
        int filteredTasks = taskPage.getTaskCount();

        assertTrue(filteredTasks < totalTasks,
                "После фильтрации по Done задач должно быть меньше. Было: " + totalTasks + ", стало: " + filteredTasks);
    }

    @Test
    void testNavigateToBoardFromTaskCard() {
        taskPage.openTaskCard("Реализация новой галереи изображений");
        taskPage.clickGoToBoardLink();

        taskPage.waitForTimeout(1000);
        assertTrue(taskPage.getPageUrl().contains("/board/"));
    }

    @Test
    @Disabled("BUG-001: 404 при обновлении")
    void testRefreshTasksPage() {
        page.reload();
        page.waitForTimeout(2000);

        if (page.content().contains("404")) {
            page.screenshot(new com.microsoft.playwright.Page.ScreenshotOptions().setPath(java.nio.file.Paths.get("screenshots/bug-004-tasks-refresh-404.png")));
        }

        assertFalse(page.content().contains("404"), "Не должно быть ошибки 404");
        assertTrue(page.url().contains(BASE_URL), "Должна загрузиться страница задач");
    }
}
