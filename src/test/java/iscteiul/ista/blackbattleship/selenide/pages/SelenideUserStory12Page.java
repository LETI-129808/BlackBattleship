package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object em Selenide para a US-12 (Partida Privada com Amigo via Hiperligacao)
 * na plataforma Battleship Online.
 */
public class SelenideUserStory12Page {

    private final SelenideElement playWithFriendButton = $x("//button[contains(normalize-space(), 'Play with a friend')]");
    private final SelenideElement consentActionButton = $x(
            "//button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'agree') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'do not consent')]"
    );
    private final SelenideElement shareLinkIndicator = $x(
            "//input[contains(@value, 'papergames.io') or contains(@readonly, 'true') or contains(@aria-label, 'copy') or contains(@placeholder, 'link')]" +
            " | //button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'copy')]" +
            " | //*[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'invite') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'link') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'friend') " +
            "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'room')]"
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
     * Valida que o botao "Play with a friend" esta visivel.
     */
    public void verifyPlayWithFriendVisible() {
        dismissConsentIfPresent();
        playWithFriendButton.shouldBe(visible);
    }

    /**
     * Clica em "Play with a friend" para criar a sala privada.
     */
    public void openPrivateFriendGame() {
        dismissConsentIfPresent();
        playWithFriendButton.shouldBe(visible, enabled).click();
    }

    /**
     * Verifica se a sala privada ou o link de convite ficou visivel/ativo.
     *
     * @return {@code true} se o URL mudou ou se surgir elemento de partilha
     */
    public boolean isPrivateRoomOrInviteVisible() {
        String currentUrl = url();
        if (!currentUrl.equals("https://papergames.io/en/battleship") && !currentUrl.equals("https://papergames.io/en/battleship/")) {
            return true;
        }
        return shareLinkIndicator.exists() && shareLinkIndicator.isDisplayed();
    }
}
