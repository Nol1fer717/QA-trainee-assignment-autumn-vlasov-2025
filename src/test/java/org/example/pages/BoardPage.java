package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

/**
 * Page Object для канбан-доски
 */
public class BoardPage {
    private final Page page;

    private Locator projectsLink;
    private Locator boardTitle;
    private Locator columnToDo;
    private Locator columnInProgress;
    private Locator columnDone;
    private Locator taskCards;
    private Locator boardLinks;

    public BoardPage(Page page) {
        this.page = page;
        initLocators();
    }

    private void initLocators() {
        this.projectsLink = page.locator("header a, [role='banner'] a")
                .filter(new Locator.FilterOptions().setHasText("ПРОЕКТЫ")).first();

        this.boardTitle = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(4));

        this.columnToDo = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("To Do").setLevel(5));
        this.columnInProgress = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("In Progress").setLevel(5));
        this.columnDone = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Done").setLevel(5));

        this.taskCards = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(6));
        this.boardLinks = page.locator("a").filter(new Locator.FilterOptions().setHasText("ДОСКЕ"));
    }

    public void navigateToProjects() {
        projectsLink.click();
        page.waitForSelector("text=Проекты");
    }

    public void waitForProjectsToLoad() {
        page.waitForSelector("h6");
        page.waitForTimeout(500);
    }

    public void goToBoardByIndex(int index) {
        boardLinks.nth(index).click();
    }

    public void waitForBoardToLoad() {
        page.waitForSelector("h5");
        page.waitForTimeout(500);
    }

    public String getBoardTitle() {
        return boardTitle.textContent();
    }

    public boolean areColumnsVisible() {
        return columnToDo.isVisible() && columnInProgress.isVisible() && columnDone.isVisible();
    }

    public int getTaskCount() {
        return taskCards.count();
    }

    public void openTaskCard(String name) {
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(name).setLevel(6)).click();
        page.waitForSelector("text=Редактирование задачи");
    }

    public void openFirstTaskCard() {
        taskCards.first().click();
        page.waitForSelector("text=Редактирование задачи");
    }

    public void closeModal() {
        page.keyboard().press("Escape");
    }
}