package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 6 para a US-01.
 * Valida que o ecrã de jogo apresenta simultaneamente duas grelhas de 10x10 (100 quadrículas cada).
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 paginaJogo;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        paginaJogo = new UserStory1(driver);
    }

    @Test
    @DisplayName("US-01: Deve apresentar duas grelhas 10x10 (100 quadrículas cada) no ecrã de partida")
    public void testVisualizacaoGrelhas10x10() {
        paginaJogo.abrirPaginaPrincipal();
        paginaJogo.iniciarPartidaContraRobot("JogadorUS01");

        assertTrue(paginaJogo.estaoAmbasGrelhasVisiveis(), "As duas grelhas 10x10 devem estar visíveis simultaneamente.");
        assertEquals(100, paginaJogo.contarCelulasGrelhaPropria(), "A grelha própria deve conter 100 quadrículas (10x10).");
        assertEquals(100, paginaJogo.contarCelulasGrelhaAdversario(), "A grelha do adversário deve conter 100 quadrículas (10x10).");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}