package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação JUnit 6 para a US-04.
 * Valida que um disparo certeiro mantém o turno ativo e permite disparar consecutivamente.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 paginaTurnoExtra;

    /**
     * Inicializa o browser e a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        paginaTurnoExtra = new UserStory4(driver);
    }

    /**
     * Testa se, após acertar num navio inimigo, o jogador mantém o turno
     * e consegue realizar um disparo extra de imediato.
     */
    @Test
    @DisplayName("US-04: Deve manter o turno ativo e permitir disparo extra após acerto")
    public void testTurnoExtraPorDisparoCerteiro() {
        paginaTurnoExtra.iniciarPartida("JogadorUS04");

        boolean acertouNavio = paginaTurnoExtra.dispararAteAcertarNavio();
        assertTrue(acertouNavio, "O jogador deve conseguir acertar em pelo menos uma quadrícula de navio adversário.");
        assertTrue(paginaTurnoExtra.isTurnoDoJogadorAtivo(), "O turno deve permanecer com o jogador após um disparo certeiro.");
        assertTrue(paginaTurnoExtra.efetuarDisparoConsecutivo(), "O jogador deve conseguir efetuar um disparo consecutivo imediato.");
    }

    /**
     * Encerra a sessão do WebDriver após o teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
