package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object em Selenide para a US-13 (Partida Individual contra o Robo)
 * na plataforma Battleship Online.
 */
public class SelenideUserStory13Page {

    private final SelenideElement playVsRobotButton = $x("//button[contains(normalize-space(), 'Play vs robot')]");
    private final SelenideElement consentActionButton = $x(
            "//button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'agree') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'do not consent')]"
    );
    private final SelenideElement robotGameIndicator = $x(
            "//*[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'robot') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'bot') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'difficulty') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'easy') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'medium') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'hard') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'start') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'place')]"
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
     * Valida que o botao "Play vs robot" esta visivel.
     */
    public void verifyPlayVsRobotVisible() {
        dismissConsentIfPresent();
        playVsRobotButton.shouldBe(visible);
    }

    /**
     * Clica em "Play vs robot" para iniciar o modo contra o robo.
     */
    public void startRobotGame() {
        dismissConsentIfPresent();
        playVsRobotButton.shouldBe(visible, enabled).click();
    }

    /**
     * Verifica se o modo contra o robo ficou ativo.
     *
     * @return {@code true} se o URL mudou ou se surgir indicador de partida contra robô
     */
    public boolean isRobotModeActive() {
        String currentUrl = url();
        if (!currentUrl.equals("https://papergames.io/en/battleship") && !currentUrl.equals("https://papergames.io/en/battleship/")) {
            return true;
        }
        return robotGameIndicator.exists() && robotGameIndicator.isDisplayed();
    }
}
