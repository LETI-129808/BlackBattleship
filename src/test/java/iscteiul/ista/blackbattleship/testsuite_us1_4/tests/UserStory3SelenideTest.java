package iscteiul.ista.blackbattleship.testsuite_us1_4.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite_us1_4.pages.UserStory3Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Classe de testes Selenide + Allure para a US-03.
 */
@Epic("BlackBattleship - Testes de Aceitação")
@Feature("Test Suite US-01 a US-04 (Selenide)")
public class UserStory3SelenideTest {

    private UserStory3Page paginaDisparo;

    @BeforeAll
    public static void configurarAmbiente() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        paginaDisparo = page(UserStory3Page.class);
    }

    @Test
    @Story("US-03: Disparo por Turnos e Feedback Visual de Impacto")
    @DisplayName("US-03 (Selenide): Disparo por turnos e feedback visual de impacto")
    public void testDisparoEFeedbackVisual() {
        paginaDisparo.prepararPartida("SelenideUS03");

        String estadoInicial = paginaDisparo.obterEstadoVisualPrimeiraCelulaAdversario();
        paginaDisparo.clicarPrimeiraCelulaAdversario();
        String estadoAposDisparo = paginaDisparo.obterEstadoVisualPrimeiraCelulaAdversario();

        assertNotEquals(estadoInicial, estadoAposDisparo,
                "A quadrícula deve exibir feedback visual após o disparo.");

        paginaDisparo.clicarPrimeiraCelulaAdversario();
        String estadoAposSegundoClique = paginaDisparo.obterEstadoVisualPrimeiraCelulaAdversario();

        assertEquals(estadoAposDisparo, estadoAposSegundoClique,
                "Não deve ser permitido disparar novamente na mesma quadrícula.");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
