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
 * Classe de testes de aceitação JUnit 6 para a US-01.
 * Valida a apresentação simultânea e as dimensões (10x10) das duas grelhas de jogo.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 paginaJogo;

    /**
     * Inicializa o WebDriver Chrome e a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        paginaJogo = new UserStory1(driver);
    }

    /**
     * Testa se ambas as grelhas (própria e do adversário) ficam visíveis
     * e contêm exatamente 100 quadrículas (10x10) após iniciar uma partida.
     */
    @Test
    @DisplayName("US-01: Deve apresentar duas grelhas de 10x10 (100 quadrículas cada)")
    public void testVisualizacaoGrelhas10x10() {
        paginaJogo.abrirPaginaPrincipal();
        paginaJogo.iniciarPartidaContraRobot("JogadorUS01");

        assertTrue(paginaJogo.isGrelhaPropriaVisivel(), "A grelha própria deve estar visível no ecrã.");
        assertTrue(paginaJogo.isGrelhaAdversarioVisivel(), "A grelha do adversário deve estar visível no ecrã.");
        assertEquals(100, paginaJogo.contarCelulasGrelhaPropria(), "A grelha própria deve ter 100 quadrículas (10x10).");
        assertEquals(100, paginaJogo.contarCelulasGrelhaAdversario(), "A grelha do adversário deve ter 100 quadrículas (10x10).");
    }

    /**
     * Encerra a sessão do browser após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
