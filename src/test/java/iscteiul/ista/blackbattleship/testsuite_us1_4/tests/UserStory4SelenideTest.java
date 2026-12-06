package iscteiul.ista.blackbattleship.testsuite_us1_4.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite_us1_4.pages.UserStory4Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes Selenide + Allure para a US-04.
 */
@Epic("BlackBattleship - Testes de Aceitação")
@Feature("Test Suite US-01 a US-04 (Selenide)")
public class UserStory4SelenideTest {

    private UserStory4Page paginaTurnoExtra;

    @BeforeAll
    public static void configurarAmbiente() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        paginaTurnoExtra = page(UserStory4Page.class);
    }

    @Test
    @Story("US-04: Turno Extra por Disparo Certeiro")
    @DisplayName("US-04 (Selenide): Turno extra por disparo certeiro")
    public void testTurnoExtraPorDisparoCerteiro() {
        paginaTurnoExtra.iniciarPartida("SelenideUS04");

        assertTrue(paginaTurnoExtra.dispararAteAcertarNavio(),
                "O jogador deve acertar num navio adversário.");
        assertTrue(paginaTurnoExtra.efetuarDisparoExtraImediato(),
                "O jogador deve manter o turno e conseguir disparar novamente de imediato.");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
