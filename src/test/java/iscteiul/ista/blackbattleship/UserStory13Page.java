package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object para a US-13 (Partida Individual contra o Robô)
 * na plataforma Battleship Online (Paper Games).
 */
public class UserStory13Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playVsRobotButton = By.xpath("//button[contains(normalize-space(), 'Play vs robot')]");
    private final By consentOverlay = By.cssSelector("div.fc-dialog-overlay, div.fc-consent-root");
    private final By consentActionButtons = By.xpath(
            "//button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'agree') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'do not consent')]"
    );
    private final By robotGameIndicator = By.xpath(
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
     * Inicializa o Page Object com o WebDriver ativo e uma espera explícita.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory13Page(WebDriver driver) {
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
     * Verifica se o botão "Play vs robot" está visível na página principal.
     *
     * @return {@code true} se o botão estiver visível
     */
    public boolean isPlayVsRobotVisible() {
        dismissConsentIfPresent();
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(playVsRobotButton));
        return button.isDisplayed();
    }

    /**
     * Clica em "Play vs robot" para iniciar ou configurar uma partida contra o robô.
     */
    public void startRobotGame() {
        dismissConsentIfPresent();
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        button.click();
    }

    /**
     * Verifica se a configuração ou o tabuleiro/fluxo contra o robô ficou visível ou ativo.
     *
     * @return {@code true} se o URL mudou ou se surgir elemento associado ao modo robô/partida
     */
    public boolean isRobotModeActive() {
        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.equals("https://papergames.io/en/battleship") && !currentUrl.equals("https://papergames.io/en/battleship/")) {
            return true;
        }

        List<WebElement> indicators = driver.findElements(robotGameIndicator);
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