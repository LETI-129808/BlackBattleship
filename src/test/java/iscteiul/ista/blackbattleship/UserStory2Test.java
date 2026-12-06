package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Classe de testes de aceitação JUnit 6 para a US-02.
 * Valida que a frota de 5 navios (17 quadrículas) é posicionada automaticamente
 * e que a partida arranca diretamente na fase de combate.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 paginaFrota;

    /**
     * Inicializa o browser e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        paginaFrota = new UserStory2(driver);
    }

    /**
     * Verifica se a frota automática ocupa exatamente 17 quadrículas (5+4+3+3+2)
     * e se o indicador de estado da partida está ativo logo após o início.
     */
    @Test
    @DisplayName("US-02: Deve posicionar automaticamente 17 quadrículas de frota e iniciar combate")
    public void testPosicionamentoAutomaticoFrota() {
        paginaFrota.iniciarNovaPartida("JogadorUS02");

        int totalQuadrículasNavios = paginaFrota.contarQuadrículasComNavios();
        String estadoAtual = paginaFrota.obterEstadoPartida();

        assertEquals(17, totalQuadrículasNavios, "A frota deve totalizar 17 quadrículas (navios de 5, 4, 3, 3 e 2).");
        assertFalse(estadoAtual.isBlank(), "O indicador de turno/combate deve estar visível imediatamente.");
    }

    /**
     * Fecha o browser no final do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
