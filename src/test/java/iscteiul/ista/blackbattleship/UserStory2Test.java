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
 * Classe de testes JUnit 6 para a US-02.
 * Valida o posicionamento automático da frota (17 quadrículas) e o arranque da fase de combate.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 paginaFrota;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        paginaFrota = new UserStory2(driver);
    }

    /**
     * Confirma que a frota automática ocupa 17 quadrículas e que o combate está ativo.
     */
    @Test
    @DisplayName("US-02: Deve posicionar automaticamente 17 quadrículas de frota e iniciar combate")
    public void testPosicionamentoAutomaticoFrota() {
        paginaFrota.iniciarNovaPartida("JogadorUS02");

        assertEquals(17, paginaFrota.contarQuadrículasComNavios(),
                "A frota gerada deve totalizar 17 quadrículas (navios de 5, 4, 3, 3 e 2).");
        assertTrue(paginaFrota.isFaseCombateAtiva(),
                "A partida deve encontrar-se na fase de combate imediatamente após o início.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
