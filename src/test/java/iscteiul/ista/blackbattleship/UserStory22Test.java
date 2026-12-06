package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da US-22: o rodapé da página dá acesso direto a outros jogos do
 * catálogo (por exemplo, o Tic Tac Toe).
 * <p>
 * Usa apenas métodos da Page Object Class {@link UserStory22}.
 */
public class UserStory22Test {

    private WebDriver driver;
    private UserStory22 page;

    /** Abre o Chrome com o mesmo tamanho de janela da gravação (550x692). */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(550, 692));
        page = new UserStory22(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Verifica que o rodapé mostra o copyright e a ligação para o Tic Tac Toe. */
    @Test
    @DisplayName("US-22: rodapé mostra o copyright e a ligação para outro jogo")
    public void footerShowsCopyrightAndGameLink() {
        page.open();
        page.pause(2000);
        page.scrollToFooter();
        page.pause(1000);

        assertAll(
                () -> assertTrue(page.getFooterText().contains("Copyright: papergames.io"),
                        "O rodapé devia mostrar o copyright da plataforma"),
                () -> assertEquals("Tic Tac Toe", page.getTicTacToeLinkText()),
                () -> assertTrue(page.getTicTacToeLinkHref().startsWith("http"),
                        "A ligação devia ter um destino")
        );
    }

    /** Verifica que clicar na ligação "Tic Tac Toe" leva ao destino da ligação. */
    @Test
    @DisplayName("US-22: ligação do rodapé navega para outro jogo do catálogo")
    public void ticTacToeLinkNavigates() {
        page.open();
        page.pause(2000);
        page.scrollToFooter();
        page.pause(1000);

        String startUrl = page.getCurrentUrl();
        String expected = stripTrailingSlash(page.getTicTacToeLinkHref());
        String destination = stripTrailingSlash(page.clickTicTacToeLink());
        page.pause(1000);

        assertAll(
                () -> assertNotEquals(startUrl, destination, "A ligação devia levar a uma página diferente"),
                () -> assertTrue(destination.startsWith(expected) || expected.startsWith(destination),
                        "O destino devia ser o da ligação: esperado " + expected + " mas foi " + destination)
        );
    }

    private static String stripTrailingSlash(String url) {
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }
}