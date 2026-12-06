package iscteiul.ista.blackbattleship.testsuite_us1_4.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite_us1_4.pages.UserStory1Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes Selenide + Allure para a US-01.
 */
@Epic("BlackBattleship - Testes de Aceitação")
@Feature("Test Suite US-01 a US-04 (Selenide)")
public class UserStory1SelenideTest {

    private UserStory1Page paginaJogo;

    @BeforeAll
    public static void configurarAmbiente() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        paginaJogo = page(UserStory1Page.class);
    }

    @Test
    @Story("US-01: Visualização das Grelhas de Jogo (10x10)")
    @DisplayName("US-01 (Selenide): Visualização das duas grelhas de jogo 10x10")
    public void testVisualizacaoGrelhas10x10() {
        paginaJogo.abrirPaginaPrincipal();
        paginaJogo.iniciarPartidaContraRobot("SelenideUS01");

        assertTrue(paginaJogo.estaoAmbasGrelhasVisiveis(), "As duas grelhas 10x10 devem estar visíveis.");
        assertEquals(100, paginaJogo.contarCelulasGrelhaPropria(), "A grelha própria deve ter 100 quadrículas.");
        assertEquals(100, paginaJogo.contarCelulasGrelhaAdversario(), "A grelha adversária deve ter 100 quadrículas.");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
