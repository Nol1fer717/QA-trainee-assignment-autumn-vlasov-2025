package org.example.tests;

import org.example.BaseTest;
import org.example.pages.BoardPage;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для канбан-доски
 */
public class BoardTest extends BaseTest {

    private BoardPage boardPage;

    @BeforeEach
    void setUp() {
        navigateToHome();
        boardPage = new BoardPage(page);
    }

    @Test
    void testOpenTaskCardFromBoard() {
        boardPage.navigateToProjects();
        boardPage.waitForProjectsToLoad();

        boardPage.goToBoardByIndex(0);
        boardPage.waitForBoardToLoad();

        assertTrue(boardPage.getTaskCount() > 0, "Должны быть задачи на доске");

        boardPage.openFirstTaskCard();
        boardPage.closeModal();
    }
}
