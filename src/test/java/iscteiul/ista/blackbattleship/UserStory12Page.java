package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object para a US-12 (Partida Privada com Amigo via Hiperligação Partilhável)
 * na plataforma Battleship Online (Paper Games).
 */
public class UserStory12Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playWithFriendButton = By.xpath("//button[contains(normalize-space(), 'Play with a friend')]");
    private final By consentOverlay = By.cssSelector("div.fc-dialog-overlay, div.fc-consent-root");
    private final By consentActionButtons = By.xpath(
            "//button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'agree') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'do not consent')]"
    );
    private final By shareLinkIndicator = By.xpath(
            "//input[contains(@value, 'papergames.io') or contains(@readonly, 'true') or contains(@aria-label, 'copy') or contains(@placeholder, 'link')]" +
                    " | //button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'copy')]" +
                    " | //*[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'invite') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'link') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'friend') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'room')]"
    );

    /**
     * Inicializa o Page Object com o WebDriver ativo e uma espera explícita.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory12Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Fecha ou resolve o diálogo de consentimento de cookies caso bloqueie a interação.
     */
    public void dismissConsentIfPresent() {
        List<WebElement> overlays = driver.findElements(consentOverlay);
        if (overlays.isEmpty()) {
            return;
        }

        List<WebElement> buttons = driver.findElements(consentActionButtons);
        for (WebElement btn : buttons) {
            try {
                if (btn.isDisplayed() && btn.isEnabled()) {
                    btn.click();
                    new WebDriverWait(driver, Duration.ofSeconds(5))
                            .until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.fc-dialog-overlay")));
                    return;
                }
            } catch (Exception ignored) {
                // Tenta o próximo botão disponível
            }
        }
    }

    /**
     * Verifica se o botão "Play with a friend" está visível na página principal.
     *
     * @return {@code true} se o botão estiver visível
     */
    public boolean isPlayWithFriendVisible() {
        dismissConsentIfPresent();
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(playWithFriendButton));
        return button.isDisplayed();
    }

    /**
     * Clica em "Play with a friend" para criar uma partida privada com convite/link.
     */
    public void openPrivateFriendGame() {
        dismissConsentIfPresent();
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playWithFriendButton));
        button.click();
    }

    /**
     * Verifica se a sala privada ou o mecanismo de partilha de hiperligação ficou visível ou ativo.
     *
     * @return {@code true} se o URL mudou ou se surgir elemento associado ao convite/link
     */
    public boolean isPrivateRoomOrInviteVisible() {
        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.equals("https://papergames.io/en/battleship") && !currentUrl.equals("https://papergames.io/en/battleship/")) {
            return true;
        }

        List<WebElement> indicators = driver.findElements(shareLinkIndicator);
        for (WebElement el : indicators) {
            try {
                if (el.isDisplayed()) {
                    return true;
                }
            } catch (Exception ignored) {
                // Ignora elementos transitórios
            }
        }
        return false;
    }
}