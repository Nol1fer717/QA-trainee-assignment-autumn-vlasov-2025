package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

/**
 * Page Object для страницы задач
 */
public class TaskPage {
    private final Page page;

    private Locator createTaskButton;
    private Locator projectsLink;
    private Locator searchInput;
    private Locator statusFilterCombobox;
    private Locator boardFilterCombobox;
    private Locator modalTitle;
    private Locator taskNameInput;
    private Locator taskDescriptionInput;
    private Locator projectSelector;
    private Locator prioritySelector;
    private Locator statusSelector;
    private Locator assigneeSelector;
    private Locator submitButton;
    private Locator updateButton;
    private Locator goToBoardLink;
    private Locator taskCards;
    private Locator noTasksMessage;

    public TaskPage(Page page) {
        this.page = page;
        initLocators();
    }

    private void initLocators() {
        this.createTaskButton = page.locator("header button, [role='banner'] button").first();
        this.projectsLink = page.locator("header a, [role='banner'] a")
                .filter(new Locator.FilterOptions().setHasText("ПРОЕКТЫ")).first();

        this.searchInput = page.getByPlaceholder("Поиск");
        this.statusFilterCombobox = page.getByRole(AriaRole.COMBOBOX).nth(0);
        this.boardFilterCombobox = page.getByRole(AriaRole.COMBOBOX).nth(1);

        Locator modal = page.locator("[role='dialog'], [role='presentation']").last();
        this.modalTitle = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(5));
        this.taskNameInput = page.getByLabel("Название");
        this.taskDescriptionInput = page.getByLabel("Описание");
        this.projectSelector = modal.getByRole(AriaRole.COMBOBOX).nth(0);
        this.prioritySelector = modal.getByRole(AriaRole.COMBOBOX).nth(1);
        this.statusSelector = modal.getByRole(AriaRole.COMBOBOX).nth(2);
        this.assigneeSelector = modal.getByRole(AriaRole.COMBOBOX).nth(3);
        this.submitButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("СОЗДАТЬ"));
        this.updateButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("ОБНОВИТЬ"));
        this.goToBoardLink = page.locator("a").filter(new Locator.FilterOptions().setHasText("ПЕРЕЙТИ НА ДОСКУ"));

        this.taskCards = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(6));
        this.noTasksMessage = page.getByText("Задачи не найдены");
    }

    public void openCreateTaskModal() {
        createTaskButton.click();
        page.waitForSelector("text=Создание задачи");
    }

    public void navigateToProjects() {
        projectsLink.click();
        page.waitForSelector("text=Проекты");
    }

    public void fillTaskName(String name) {
        taskNameInput.click();
        taskNameInput.fill(name);
    }

    public void fillTaskDescription(String desc) {
        taskDescriptionInput.click();
        taskDescriptionInput.fill(desc);
    }

    public void selectProject(String name) {
        projectSelector.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(name)).click();
    }

    public void selectPriority(String priority) {
        prioritySelector.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(priority)).click();
    }

    public void selectAssignee(String name) {
        assigneeSelector.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(name)).click();
    }

    public void selectStatus(String status) {
        statusSelector.click();
        page.waitForTimeout(500);
        page.locator("[role='option']").filter(new Locator.FilterOptions().setHasText(status)).first().click();
        page.waitForTimeout(300);
    }

    public void clickCreateButton() {
        submitButton.click();
    }

    public void clickUpdateButton() {
        updateButton.click();
        page.waitForTimeout(1000);
    }

    public boolean isCreateButtonEnabled() {
        return submitButton.isEnabled();
    }

    public boolean isStatusFieldDisabled() {
        return statusSelector.isDisabled();
    }

    public String getCurrentStatus() {
        return statusSelector.textContent();
    }

    public void openTaskCard(String name) {
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(name).setLevel(6)).click();
        page.waitForSelector("text=Редактирование задачи");
    }

    public void openFirstTaskCard() {
        taskCards.first().click();
        page.waitForSelector("text=Редактирование задачи");
    }

    public void clickGoToBoardLink() {
        goToBoardLink.click();
    }

    public boolean isGoToBoardLinkVisible() {
        page.waitForTimeout(500);
        return goToBoardLink.isVisible();
    }

    public void closeModal() {
        page.keyboard().press("Escape");
    }

    public String getModalTitle() {
        return modalTitle.textContent();
    }

    public void searchTask(String text) {
        searchInput.click();
        searchInput.fill(text);
        page.waitForTimeout(1000);
    }

    public void clearSearch() {
        searchInput.clear();
        page.waitForTimeout(500);
    }

    public void filterByStatus(String status) {
        statusFilterCombobox.click();
        page.waitForTimeout(500);
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(status)).click();
        page.waitForTimeout(1000);
        page.waitForLoadState();
    }

    public void filterByBoard(String board) {
        boardFilterCombobox.click();
        page.waitForTimeout(300);
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(board)).click();
        page.waitForTimeout(1000);
        page.waitForLoadState();
    }

    public void resetFilters() {
        clearSearch();
        filterByStatus("Все");
        filterByBoard("Все");
    }

    public int getTaskCount() {
        page.waitForTimeout(300);
        return taskCards.count();
    }

    public String getFirstTaskName() {
        return taskCards.first().textContent();
    }

    public boolean isNoTasksMessageVisible() {
        return noTasksMessage.isVisible();
    }

    public String getPageUrl() {
        return page.url();
    }

    public void waitForTimeout(int ms) {
        page.waitForTimeout(ms);
    }
}