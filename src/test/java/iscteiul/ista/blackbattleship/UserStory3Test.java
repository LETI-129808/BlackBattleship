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
 * Classe de testes de aceitação JUnit 6 para a US-03.
 * Valida o feedback visual imediato (fogo ou água) ao disparar e o bloqueio de disparos repetidos.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 paginaDisparo;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        paginaDisparo = new UserStory3(driver);
    }

    /**
     * Verifica se o disparo numa quadrícula gera feedback visual de impacto ou água
     * e se um segundo clique na mesma quadrícula mantém o estado inalterado.
     */
    @Test
    @DisplayName("US-03: Deve exibir feedback visual após disparo e impedir disparo repetido")
    public void testDisparoEFeedbackVisual() {
        paginaDisparo.prepararPartida("JogadorUS03");

        String estadoAposPrimeiroDisparo = paginaDisparo.dispararNaPrimeiraCelulaAdversario();
        assertTrue(
                paginaDisparo.temFeedbackVisualValido(estadoAposPrimeiroDisparo),
                "A quadrícula deve apresentar feedback visual de fogo (acerto) ou água (falha)."
        );

        String estadoAposSegundoClique = paginaDisparo.tentarDispararNovamenteNaMesmaCelula();
        assertEquals(
                estadoAposPrimeiroDisparo,
                estadoAposSegundoClique,
                "Não deve ser possível alterar o estado de uma quadrícula já revelada."
        );
    }

    /**
     * Encerra o browser no fim do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
