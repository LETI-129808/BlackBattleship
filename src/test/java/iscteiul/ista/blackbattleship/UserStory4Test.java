package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 6 para a US-04.
 * Valida que o jogador mantém o turno e consegue disparar novamente de imediato após acertar num navio.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 paginaTurnoExtra;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        paginaTurnoExtra = new UserStory4(driver);
    }

    /**
     * Verifica que, após atingir um navio inimigo, o jogador pode efetuar um disparo extra consecutivo.
     */
    @Test
    @DisplayName("US-04: Deve manter o turno ativo e permitir disparo extra após acerto")
    public void testTurnoExtraPorDisparoCerteiro() {
        paginaTurnoExtra.iniciarPartida("JogadorUS04");

        assertTrue(paginaTurnoExtra.dispararAteAcertarNavio(),
                "O jogador deve conseguir acertar em pelo menos uma quadrícula de navio adversário.");
        assertTrue(paginaTurnoExtra.efetuarDisparoExtraImediato(),
                "O jogador deve manter a vez e conseguir disparar imediatamente numa nova quadrícula.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}