package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit para a US-16:
 * Acesso gratuito como convidado (Guest) sem necessidade de registo prévio.
 */
public class UserStory16Test {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private WebDriver driver;
    private UserStory16Page page;

    /**
     * Prepara o navegador e abre a página inicial do Battleship Online.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(BASE_URL);
        page = new UserStory16Page(driver);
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
     * Valida que um visitante acede ao jogo em modo convidado sem registo obrigatório
     * e consegue interagir com uma opção de jogo disponível.
     *
     * @throws InterruptedException caso a pausa de observação seja interrompida
     */
    @Test
    void guestAccessWithoutRegistration() throws InterruptedException {
        assertTrue(page.isGamePageLoaded(), "A página do Battleship Online devia carregar.");
        Thread.sleep(1500);

        assertTrue(page.isLoginOptionVisible(), "A opção de Login devia estar visível no cabeçalho.");
        Thread.sleep(1500);

        page.clickPlayVsRobot();
        Thread.sleep(2000);
    }
}
