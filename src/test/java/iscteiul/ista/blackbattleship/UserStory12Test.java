package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit para a US-12:
 * Partida privada com amigo via hiperligação partilhável no Battleship Online.
 */
public class UserStory12Test {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private WebDriver driver;
    private UserStory12Page page;

    /**
     * Prepara o navegador e abre a página inicial do Battleship Online.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(BASE_URL);
        page = new UserStory12Page(driver);
    }

    /**
     * Fecha o navegador após cada execução de teste.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Valida que o jogador consegue abrir o fluxo de partida privada com amigo
     * e visualizar opção de convite ou sala privada.
     *
     * @throws InterruptedException caso a pausa de observação seja interrompida
     */
    @Test
    void createPrivateFriendMatch() throws InterruptedException {
        assertTrue(page.isPlayWithFriendVisible(), "O botão 'Play with a friend' devia estar visível.");
        Thread.sleep(1500);

        page.openPrivateFriendGame();
        Thread.sleep(2000);

        assertTrue(page.isPrivateRoomOrInviteVisible(), "A sala privada ou opção de convite/link devia ficar visível após clicar em 'Play with a friend'.");
        Thread.sleep(1500);
    }
}