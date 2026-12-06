package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit para a US-11:
 * Partida online contra jogador aleatório (Matchmaking) no Battleship Online.
 */
public class UserStory11Test {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private WebDriver driver;
    private UserStory11Page page;

    /**
     * Prepara o navegador e abre a página inicial do Battleship Online.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(BASE_URL);
        page = new UserStory11Page(driver);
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
     * Valida que o jogador consegue iniciar o modo "Play online" para emparelhamento aleatório.
     *
     * @throws InterruptedException caso a pausa de observação seja interrompida
     */
    @Test
    void startRandomOnlineGame() throws InterruptedException {
        assertTrue(page.isPlayOnlineVisible(), "O botão 'Play online' devia estar visível.");
        Thread.sleep(1500);

        page.startOnlineMatchmaking();
        Thread.sleep(2000);

        assertTrue(page.isMatchmakingOrGameStarted(), "O emparelhamento ou a partida online devia iniciar após clicar em 'Play online'.");
        Thread.sleep(1500);
    }
}