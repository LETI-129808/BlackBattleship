package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class da US-06 (Utilização de Míssil Simples Ilimitado).
 * <p>
 * Contém apenas as operações sobre a página (localizadores CSS/XPath e interações).
 * As asserções ficam na classe {@link UserStory6Test}.
 * <p>
 * ATENÇÃO: todos os localizadores marcados com TODO são provisórios e têm de ser
 * substituídos pelos obtidos no Selenium IDE / Inspect Element.
 */
public class UserStory6 {

    /** URL da página do jogo (TODO: confirmar no browser). */
    private static final String URL = "https://papergames.io/en/battleship";

    // ---------- Localizadores (TODO: substituir) ----------
    private static final By COOKIES_ACCEPT_BUTTON = By.cssSelector("TODO-botao-aceitar-cookies");
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("TODO-botao-jogar-contra-o-robo");
    private static final By NICKNAME_INPUT = By.cssSelector("TODO-campo-nickname");
    private static final By NICKNAME_CONFIRM_BUTTON = By.cssSelector("TODO-botao-confirmar-nickname");
    /** Quadrículas da grelha do ADVERSÁRIO (as 100). */
    private static final By ENEMY_CELLS = By.cssSelector("TODO-quadriculas-grelha-adversario");
    /** Quadrículas da grelha do adversário que já foram reveladas (acerto ou água). */
    private static final By ENEMY_REVEALED_CELLS = By.cssSelector("TODO-quadriculas-reveladas-adversario");
    /** Elemento que indica que o míssil simples está selecionado. */
    private static final By SIMPLE_MISSILE_SELECTED = By.cssSelector("TODO-missil-simples-selecionado");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * @param driver instância do WebDriver já criada pela classe de testes
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página do jogo. */
    public void open() {
        driver.get(URL);
    }

    /** Aceita os cookies, caso o aviso apareça. */
    public void acceptCookiesIfPresent() {
        List<WebElement> buttons = driver.findElements(COOKIES_ACCEPT_BUTTON);
        if (!buttons.isEmpty() && buttons.get(0).isDisplayed()) {
            buttons.get(0).click();
        }
    }

    /** Clica no botão "Jogar contra o robô". */
    public void playAgainstRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT_BUTTON)).click();
    }

    /**
     * Se o jogo pedir um nickname, preenche-o e confirma; caso contrário não faz nada.
     *
     * @param nickname nickname a usar na partida
     */
    public void fillNicknameIfAsked(String nickname) {
        List<WebElement> inputs = driver.findElements(NICKNAME_INPUT);
        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
            inputs.get(0).clear();
            inputs.get(0).sendKeys(nickname);
            driver.findElement(NICKNAME_CONFIRM_BUTTON).click();
        }
    }

    /** Espera até a grelha do adversário estar visível com as 100 quadrículas. */
    public void waitForBattleStart() {
        wait.until(d -> d.findElements(ENEMY_CELLS).size() == 100);
    }

    /** @return {@code true} se o míssil simples estiver selecionado */
    public boolean isSimpleMissileSelected() {
        return !driver.findElements(SIMPLE_MISSILE_SELECTED).isEmpty();
    }

    /** @return número de quadrículas já reveladas na grelha do adversário */
    public int countRevealedEnemyCells() {
        return driver.findElements(ENEMY_REVEALED_CELLS).size();
    }

    /**
     * Dispara sobre uma quadrícula da grelha do adversário.
     *
     * @param index posição da quadrícula (0 a 99, linha a linha)
     */
    public void fireAtEnemyCell(int index) {
        List<WebElement> cells = driver.findElements(ENEMY_CELLS);
        cells.get(index).click();
    }

    /**
     * Espera até que o número de quadrículas reveladas seja o esperado.
     *
     * @param expected número esperado de quadrículas reveladas
     */
    public void waitForRevealedEnemyCells(int expected) {
        wait.until(d -> countRevealedEnemyCells() == expected);
    }

    /**
     * Pausa curta para a execução se parecer com a de um humano (pedido na ficha).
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