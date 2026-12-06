package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Classe de testes JUnit 6 para a US-03.
 * Valida o feedback visual imediato após disparo e a impossibilidade de disparar duas vezes na mesma quadrícula.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 paginaDisparo;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        paginaDisparo = new UserStory3(driver);
    }

    /**
     * Testa se disparar numa quadrícula altera o seu estado visual (fogo ou água)
     * e se clicar novamente na mesma quadrícula mantém o estado inalterado.
     */
    @Test
    @DisplayName("US-03: Deve exibir feedback visual após disparo e bloquear novo disparo na mesma quadrícula")
    public void testDisparoEFeedbackVisual() {
        paginaDisparo.prepararPartida("JogadorUS03");

        String estadoInicial = paginaDisparo.obterEstadoVisualPrimeiraCelulaAdversario();
        paginaDisparo.clicarPrimeiraCelulaAdversario();
        String estadoAposPrimeiroDisparo = paginaDisparo.obterEstadoVisualPrimeiraCelulaAdversario();

        assertNotEquals(estadoInicial, estadoAposPrimeiroDisparo,
                "A quadrícula deve apresentar feedback visual (fogo ou salpico de água) após o disparo.");

        paginaDisparo.clicarPrimeiraCelulaAdversario();
        String estadoAposSegundoClique = paginaDisparo.obterEstadoVisualPrimeiraCelulaAdversario();

        assertEquals(estadoAposPrimeiroDisparo, estadoAposSegundoClique,
                "Não deve ser possível alterar uma quadrícula já revelada.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
