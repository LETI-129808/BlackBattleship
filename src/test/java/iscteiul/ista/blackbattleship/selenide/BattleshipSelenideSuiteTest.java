package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.SelenideUserStory11Page;
import iscteiul.ista.blackbattleship.selenide.pages.SelenideUserStory12Page;
import iscteiul.ista.blackbattleship.selenide.pages.SelenideUserStory13Page;
import iscteiul.ista.blackbattleship.selenide.pages.SelenideUserStory16Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Bateria de testes de aceitacao em Selenide (com integracao Allure Report)
 * para as User Stories US-16, US-11, US-12 e US-13 no Battleship Online.
 */
public class BattleshipSelenideSuiteTest {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    /**
     * Configura o navegador Selenide e regista o listener do Allure Selenide.
     */
    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    /**
     * Abre a pagina inicial do Battleship Online antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        open(BASE_URL);
    }

    /**
     * Fecha o navegador apos cada teste para garantir isolamento entre cenarios.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Valida a US-16: acesso gratuito como convidado sem registo obrigatorio.
     */
    @Test
    @DisplayName("US-16: Acesso gratuito como convidado sem registo")
    void testUserStory16GuestAccess() {
        SelenideUserStory16Page page = new SelenideUserStory16Page();
        page.verifyGamePageLoaded();
        page.verifyLoginOptionVisible();
        page.clickPlayVsRobot();
    }

    /**
     * Valida a US-11: partida online contra jogador aleatorio (matchmaking).
     */
    @Test
    @DisplayName("US-11: Partida online contra jogador aleatorio")
    void testUserStory11OnlineMatchmaking() {
        SelenideUserStory11Page page = new SelenideUserStory11Page();
        page.verifyPlayOnlineVisible();
        page.startOnlineMatchmaking();
        Selenide.sleep(1500);
        assertTrue(page.isMatchmakingOrGameStarted(), "O emparelhamento online devia iniciar.");
    }

    /**
     * Valida a US-12: partida privada com amigo via hiperligacao partilhavel.
     */
    @Test
    @DisplayName("US-12: Partida privada com amigo via link")
    void testUserStory12PrivateFriendMatch() {
        SelenideUserStory12Page page = new SelenideUserStory12Page();
        page.verifyPlayWithFriendVisible();
        page.openPrivateFriendGame();
        Selenide.sleep(1500);
        assertTrue(page.isPrivateRoomOrInviteVisible(), "A sala privada ou link de convite devia ficar visivel.");
    }

    /**
     * Valida a US-13: partida individual contra o robo.
     */
    @Test
    @DisplayName("US-13: Partida individual contra o robo")
    void testUserStory13PlayVsRobot() {
        SelenideUserStory13Page page = new SelenideUserStory13Page();
        page.verifyPlayVsRobotVisible();
        page.startRobotGame();
        Selenide.sleep(1500);
        assertTrue(page.isRobotModeActive(), "O modo contra o robo devia ficar ativo.");
    }
}
