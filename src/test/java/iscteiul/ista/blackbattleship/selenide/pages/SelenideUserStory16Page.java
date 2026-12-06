package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

/**
 * Page Object em Selenide para a US-16 (Acesso gratuito como convidado sem registo)
 * na plataforma Battleship Online.
 */
public class SelenideUserStory16Page {

    private final SelenideElement pageHeading = $x("//h1[contains(normalize-space(), 'Battleship Online')]");
    private final SelenideElement loginButton = $x("//button[contains(normalize-space(), 'Login')] | //a[contains(normalize-space(), 'Login')]");
    private final SelenideElement playVsRobotButton = $x("//button[contains(normalize-space(), 'Play vs robot')]");
    private final SelenideElement consentActionButton = $x(
            "//button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'agree') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'do not consent')]"
    );

    /**
     * Fecha o dialogo de consentimento de cookies caso esteja visivel.
     */
    public void dismissConsentIfPresent() {
        if (consentActionButton.exists() && consentActionButton.isDisplayed()) {
            consentActionButton.shouldBe(enabled).click();
        }
    }

    /**
     * Valida que o cabecalho principal do jogo esta visivel.
     */
    public void verifyGamePageLoaded() {
        pageHeading.shouldBe(visible);
    }

    /**
     * Valida que a opcao de Login esta visivel.
     */
    public void verifyLoginOptionVisible() {
        dismissConsentIfPresent();
        loginButton.shouldBe(visible);
    }

    /**
     * Clica na opcao "Play vs robot" em modo convidado.
     */
    public void clickPlayVsRobot() {
        dismissConsentIfPresent();
        playVsRobotButton.shouldBe(visible, enabled).click();
    }
}
