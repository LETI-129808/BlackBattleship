package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object para a US-16 (Acesso gratuito como convidado sem registo)
 * na plataforma Battleship Online (Paper Games).
 */
public class UserStory16Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageHeading = By.xpath("//h1[contains(normalize-space(), 'Battleship Online')]");
    private final By loginButton = By.xpath("//button[contains(normalize-space(), 'Login')] | //a[contains(normalize-space(), 'Login')]");
    private final By playVsRobotButton = By.xpath("//button[contains(normalize-space(), 'Play vs robot')]");
    private final By consentOverlay = By.cssSelector("div.fc-dialog-overlay, div.fc-consent-root");
    private final By consentActionButtons = By.xpath(
            "//button[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'agree') " +
                    "or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'do not consent')]"
    );

    /**
     * Inicializa o Page Object com o WebDriver ativo e uma espera explícita.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory16Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Fecha ou resolve o diálogo de consentimento de cookies caso esteja a bloquear a página.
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
                // Tenta o próximo botão disponível se este não for clicável
            }
        }
    }

    /**
     * Verifica se o título principal do jogo está visível para o visitante.
     *
     * @return {@code true} se o cabeçalho estiver visível
     */
    public boolean isGamePageLoaded() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeading));
        return heading.isDisplayed();
    }

    /**
     * Verifica se a opção de Login está presente na interface sem bloquear o acesso inicial.
     *
     * @return {@code true} se o elemento de Login estiver visível
     */
    public boolean isLoginOptionVisible() {
        dismissConsentIfPresent();
        WebElement login = wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
        return login.isDisplayed();
    }

    /**
     * Clica na opção "Play vs robot" disponível em modo convidado.
     */
    public void clickPlayVsRobot() {
        dismissConsentIfPresent();
        WebElement playRobot = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        playRobot.click();
    }
}