package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object em Selenide para a US-11 (Partida Online contra Jogador Aleatorio)
 * na plataforma Battleship Online.
 */
public class SelenideUserStory11Page {

    private final SelenideElement playOnlineButton = $x("//button[contains(normalize-space(), 'Play online')]");
    private final SelenideElement consentActionButton = $x(
            "//button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'agree') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'do not consent')]"
    );
    private final SelenideElement matchmakingIndicator = $x(
            "//*[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'searching') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'finding') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'match') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'waiting') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'cancel')]"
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
     * Valida que o botao "Play online" esta visivel.
     */
    public void verifyPlayOnlineVisible() {
        dismissConsentIfPresent();
        playOnlineButton.shouldBe(visible);
    }

    /**
     * Clica em "Play online" para iniciar o emparelhamento aleatorio.
     */
    public void startOnlineMatchmaking() {
        dismissConsentIfPresent();
        playOnlineButton.shouldBe(visible, enabled).click();
    }

    /**
     * Verifica se o emparelhamento ou a partida online ficou ativo.
     *
     * @return {@code true} se o URL mudou ou se surgir indicador de procura
     */
    public boolean isMatchmakingOrGameStarted() {
        String currentUrl = url();
        if (!currentUrl.equals("https://papergames.io/en/battleship") && !currentUrl.equals("https://papergames.io/en/battleship/")) {
            return true;
        }
        return matchmakingIndicator.exists() && matchmakingIndicator.isDisplayed();
    }
}
