package iscteiul.ista.blackbattleship.testsuite_us1_4.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite_us1_4.pages.UserStory2Page;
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
 * Classe de testes Selenide + Allure para a US-02.
 */
@Epic("BlackBattleship - Testes de Aceitação")
@Feature("Test Suite US-01 a US-04 (Selenide)")
public class UserStory2SelenideTest {

    private UserStory2Page paginaFrota;

    @BeforeAll
    public static void configurarAmbiente() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        paginaFrota = page(UserStory2Page.class);
    }

    @Test
    @Story("US-02: Posicionamento Aleatório Automático da Frota")
    @DisplayName("US-02 (Selenide): Posicionamento automático da frota (17 quadrículas)")
    public void testPosicionamentoAutomaticoFrota() {
        paginaFrota.iniciarNovaPartida("SelenideUS02");

        assertEquals(17, paginaFrota.contarQuadriculasComNavios(),
                "A frota gerada deve totalizar 17 quadrículas (5, 4, 3, 3 e 2).");
        assertTrue(paginaFrota.isFaseCombateAtiva(),
                "A fase de combate deve iniciar imediatamente.");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
