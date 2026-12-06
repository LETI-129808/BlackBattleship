package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da US-06 (Utilização de Míssil Simples Ilimitado).
 * <p>
 * Contém apenas as operações sobre a página (localizadores CSS e interações).
 * As asserções ficam na classe {@link UserStory6Test}.
 * <p>
 * Os localizadores vêm da gravação feita no Selenium IDE (UserStoryTest6).
 */
public class UserStory6 {

    /** URL da página do jogo. */
    private static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Jogar contra o robô" (passo 13 da gravação; confirmar que é este). */
    private static final By PLAY_VS_ROBOT_BUTTON = By.cssSelector(".w-100:nth-child(2) > .btn > .front");

    /** Quadrícula 5-4 disparada na gravação (passo 7); confirmar que pertence à grelha do adversário. */
    private static final By TARGET_CELL = By.cssSelector(".cell-5-4 .circle");

    /** Contentor da quadrícula 5-4, usado para comparar o estado antes e depois do disparo. */
    private static final By TARGET_CELL_CONTAINER =
            By.xpath("ancestor::*[contains(concat(' ', normalize-space(@class), ' '), ' cell-5-4 ')][1]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * @param driver instância do WebDriver criada pela classe de testes
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página do jogo. */
    public void open() {
        driver.get(URL);
    }

    /** Clica no botão para jogar contra o robô. */
    public void playAgainstRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT_BUTTON)).click();
    }

    /** Espera até a quadrícula alvo estar visível na grelha do adversário. */
    public void waitForTargetCell() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(TARGET_CELL));
    }

    /**
     * Devolve o HTML da quadrícula alvo e do seu elemento pai. Serve para
     * detetar que a quadrícula mudou depois do disparo (fogo ou água).
     *
     * @return representação em texto do estado atual da quadrícula
     */
    public String getTargetCellSnapshot() {
        WebElement cell = driver.findElement(TARGET_CELL);
        return cell.findElement(TARGET_CELL_CONTAINER).getAttribute("outerHTML");
    }

    /** Dispara sobre a quadrícula alvo com o míssil simples (selecionado por omissão). */
    public void fireAtTargetCell() {
        wait.until(ExpectedConditions.elementToBeClickable(TARGET_CELL)).click();
    }

    /**
     * Espera até o estado da quadrícula alvo ser diferente do indicado.
     *
     * @param before estado da quadrícula antes do disparo
     */
    public void waitUntilTargetCellChanges(String before) {
        wait.until(d -> !getTargetCellSnapshot().equals(before));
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