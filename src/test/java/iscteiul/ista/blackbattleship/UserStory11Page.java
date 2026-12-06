package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object para a US-11 (Partida Online contra Jogador Aleatório / Matchmaking)
 * na plataforma Battleship Online (Paper Games).
 */
public class UserStory11Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playOnlineButton = By.xpath("//button[contains(normalize-space(), 'Play online')]");
    private final By consentOverlay = By.cssSelector("div.fc-dialog-overlay, div.fc-consent-root");
    private final By consentActionButtons = By.xpath(
            "//button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'agree') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'do not consent')]"
    );
    private final By matchmakingOrGameIndicator = By.xpath(
            "//*[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'searching') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'finding') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'match') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'waiting') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'cancel')]"
    );

    /**
     * Inicializa o Page Object com o WebDriver ativo e uma espera explícita.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory11Page(WebDriver driver) {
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
     * Verifica se o botão "Play online" está visível na página principal.
     *
     * @return {@code true} se o botão estiver visível
     */
    public boolean isPlayOnlineVisible() {
        dismissConsentIfPresent();
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(playOnlineButton));
        return button.isDisplayed();
    }

    /**
     * Clica em "Play online" para iniciar o emparelhamento aleatório.
     */
    public void startOnlineMatchmaking() {
        dismissConsentIfPresent();
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playOnlineButton));
        button.click();
    }

    /**
     * Verifica se o processo de emparelhamento ou a entrada na partida ficou ativo.
     *
     * @return {@code true} se o URL mudou ou se surgir indicador de procura/partida
     */
    public boolean isMatchmakingOrGameStarted() {
        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.equals("https://papergames.io/en/battleship") && !currentUrl.equals("https://papergames.io/en/battleship/")) {
            return true;
        }

        List<WebElement> indicators = driver.findElements(matchmakingOrGameIndicator);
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