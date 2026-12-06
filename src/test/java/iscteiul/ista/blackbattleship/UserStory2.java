package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class correspondente à US-02 (Posicionamento Aleatório Automático da Frota).
 * Encapsula a verificação dos navios gerados automaticamente e do início imediato do combate.
 */
public class UserStory2 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String URL_JOGO = "https://url-do-jogo-batalha-naval.example.com";

    // Localizadores CSS/XPath (ajustar conforme o DOM real da página)
    private final By campoNickname = By.cssSelector("input[name='nickname'], #nickname");
    private final By botaoJogarRobot = By.cssSelector("button.play-robot, #play-bot");
    private final By celulasComNavioProprio = By.cssSelector("#player-board .cell.ship, .player-grid td.ship");
    private final By indicadorFaseCombate = By.cssSelector(".game-status, #turn-indicator");

    /**
     * Construtor da classe Page Object UserStory2.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Acede ao jogo e inicia uma partida contra o robot.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarNovaPartida(String nickname) {
        driver.get(URL_JOGO);
        pausaHumana(800);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(campoNickname));
        input.clear();
        input.sendKeys(nickname);
        pausaHumana(500);

        wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobot)).click();
        pausaHumana(1200);
    }

    /**
     * Conta quantas quadrículas na grelha própria estão ocupadas por navios da frota.
     *
     * @return Total de quadrículas ocupadas por navios (esperado: 17 para navios de 5, 4, 3, 3 e 2).
     */
    public int contarQuadrículasComNavios() {
        List<WebElement> navios = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(celulasComNavioProprio));
        pausaHumana(600);
        return navios.size();
    }

    /**
     * Obtém o texto do indicador de estado/turno para confirmar que a fase de combate já iniciou.
     *
     * @return Texto apresentado no indicador de estado da partida.
     */
    public String obterEstadoPartida() {
        WebElement estado = wait.until(ExpectedConditions.visibilityOfElementLocated(indicadorFaseCombate));
        return estado.getText();
    }

    /**
     * Simula pausa humana entre interações.
     *
     * @param milissegundos Tempo de espera em milissegundos.
     */
    private void pausaHumana(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
