package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit para a US-13:
 * Partida individual contra o robô no Battleship Online.
 */
public class UserStory13Test {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private WebDriver driver;
    private UserStory13Page page;

    /**
     * Prepara o navegador e abre a página inicial do Battleship Online.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(BASE_URL);
        page = new UserStory13Page(driver);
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
     * Valida que o jogador consegue iniciar o modo de jogo contra o robô ("Play vs robot").
     *
     * @throws InterruptedException caso a pausa de observação seja interrompida
     */
    @Test
    void startGameAgainstRobot() throws InterruptedException {
        assertTrue(page.isPlayVsRobotVisible(), "O botão 'Play vs robot' devia estar visível.");
        Thread.sleep(1500);

        page.startRobotGame();
        Thread.sleep(2000);

        assertTrue(page.isRobotModeActive(), "O modo ou configuração contra o robô devia ficar ativo após clicar em 'Play vs robot'.");
        Thread.sleep(1500);
    }
}