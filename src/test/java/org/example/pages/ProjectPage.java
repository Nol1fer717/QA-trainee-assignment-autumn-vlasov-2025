package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

/**
 * Page Object для страницы проектов
 */
public class ProjectPage {
    private final Page page;

    private Locator projectsLink;
    private Locator pageTitle;
    private Locator projectCards;
    private Locator boardLinks;
    private Locator columnToDo;
    private Locator columnInProgress;
    private Locator columnDone;
    private Locator boardTitle;
    private Locator taskCards;

    public ProjectPage(Page page) {
        this.page = page;
        initLocators();
    }

    private void initLocators() {
        this.projectsLink = page.locator("header a, [role='banner'] a")
                .filter(new Locator.FilterOptions().setHasText("ПРОЕКТЫ")).first();

        this.pageTitle = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(4));

        this.projectCards = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(6));

        this.boardLinks = page.locator("a").filter(new Locator.FilterOptions().setHasText("ДОСКЕ"));

        this.columnToDo = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("To Do").setLevel(5));
        this.columnInProgress = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("In Progress").setLevel(5));
        this.columnDone = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Done").setLevel(5));

        this.boardTitle = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(4));

        this.taskCards = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(6));
    }

    public void navigateToProjects() {
        projectsLink.click();
        page.waitForSelector("text=Проекты");
    }

    public void waitForProjectsToLoad() {
        page.waitForSelector("h6");
        page.waitForTimeout(500);
    }

    public void waitForBoardToLoad() {
        page.waitForSelector("h5");
        page.waitForTimeout(500);
    }

    public boolean isOnProjectsPage() {
        page.waitForTimeout(500);
        return pageTitle.isVisible();
    }

    public int getProjectCount() {
        return projectCards.count();
    }

    public boolean isProjectVisible(String projectName) {
        return page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName(projectName).setLevel(6)).isVisible();
    }

    public void goToBoard(String projectName) {
        Locator projectCard = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName(projectName).setLevel(6));
        projectCard.locator("xpath=following-sibling::a | ../a | ../..//a").first().click();
    }

    public void goToBoardByIndex(int index) {
        boardLinks.nth(index).click();
    }

    public String getProjectNameByIndex(int index) {
        return projectCards.nth(index).textContent();
    }

    public boolean areColumnsVisible() {
        return columnToDo.isVisible() && columnInProgress.isVisible() && columnDone.isVisible();
    }

    public String getBoardTitle() {
        return boardTitle.textContent();
    }

    public int getTaskCount() {
        return taskCards.count();
    }

    public String getPageUrl() {
        return page.url();
    }
}