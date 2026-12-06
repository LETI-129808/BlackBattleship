package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da US-20 (Consulta de Regras, Guias de Estratégia e FAQ).
 * <p>
 * Contém apenas as operações sobre a página (localizadores CSS e leitura de textos).
 * As asserções ficam na classe {@link UserStory20Test}.
 * <p>
 * Os localizadores vêm da gravação feita no Selenium IDE (UserStoryTest20).
 */
public class UserStory20 {

    /** URL da página do jogo. */
    private static final String URL = "https://papergames.io/en/battleship";

    private static final By RULES_TITLE = By.cssSelector(".cms-content > h2:nth-child(2)");
    private static final By RULES_TEXT = By.cssSelector(".cms-content > p:nth-child(3)");
    private static final By GIFTS_TITLE = By.cssSelector(".cms-content > h3:nth-child(4)");
    private static final By GIFTS_TEXT = By.cssSelector(".cms-content > p:nth-child(5)");
    private static final By WEAPONS_TITLE = By.cssSelector(".cms-content > h3:nth-child(6)");
    private static final By WEAPONS_TEXT = By.cssSelector(".cms-content > p:nth-child(7)");
    private static final By PLAY_TITLE = By.cssSelector(".cms-content > h2:nth-child(8)");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * @param driver instância do WebDriver criada pela classe de testes
     */
    public UserStory20(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página do jogo. */
    public void open() {
        driver.get(URL);
    }

    /** Desce a página até ao conteúdo informativo por baixo da área de jogo. */
    public void scrollToContent() {
        WebElement title = wait.until(ExpectedConditions.presenceOfElementLocated(RULES_TITLE));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", title);
    }

    /** @return título da secção de regras */
    public String getRulesTitle() {
        return textOf(RULES_TITLE);
    }

    /** @return texto da secção de regras */
    public String getRulesText() {
        return textOf(RULES_TEXT);
    }

    /** @return título da secção de ofertas (Gifts) */
    public String getGiftsTitle() {
        return textOf(GIFTS_TITLE);
    }

    /** @return texto da secção de ofertas (Gifts) */
    public String getGiftsText() {
        return textOf(GIFTS_TEXT);
    }

    /** @return título da secção de armas */
    public String getWeaponsTitle() {
        return textOf(WEAPONS_TITLE);
    }

    /** @return texto da secção de armas */
    public String getWeaponsText() {
        return textOf(WEAPONS_TEXT);
    }

    /** @return título da secção final sobre jogar online ou contra o computador */
    public String getPlayTitle() {
        return textOf(PLAY_TITLE);
    }

    private String textOf(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText().trim();
    }

    /**
     * Pausa curta para a execução se parecer com a de um humano.
     *
     * @param millis duração da pausa em milissegundos
     */
    public void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}