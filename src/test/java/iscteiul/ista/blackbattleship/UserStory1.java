package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class correspondente à US-01 (Visualização das Grelhas de Jogo 10x10).
 * Encapsula os localizadores e as interações com o ecrã inicial e as grelhas de partida.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL base da aplicação web de Batalha Naval (substituir pelo URL real do jogo). */
    public static final String URL_JOGO = "https://url-do-jogo-batalha-naval.example.com";

    // Localizadores CSS/XPath (ajustar conforme o DOM real da página)
    private final By campoNickname = By.cssSelector("input[name='nickname'], #nickname");
    private final By botaoJogarRobot = By.cssSelector("button.play-robot, #play-bot");
    private final By grelhaPropria = By.cssSelector("#player-board, .player-grid");
    private final By grelhaAdversario = By.cssSelector("#opponent-board, .opponent-grid");
    private final By celulasGrelhaPropria = By.cssSelector("#player-board .cell, .player-grid td");
    private final By celulasGrelhaAdversario = By.cssSelector("#opponent-board .cell, .opponent-grid td");

    /**
     * Construtor da classe Page Object UserStory1.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo no browser.
     */
    public void abrirPaginaPrincipal() {
        driver.get(URL_JOGO);
        pausaHumana(1000);
    }

    /**
     * Preenche o nickname do jogador e inicia uma partida contra o robot.
     *
     * @param nickname Nome de utilizador a utilizar na partida.
     */
    public void iniciarPartidaContraRobot(String nickname) {
        WebElement inputNome = wait.until(ExpectedConditions.visibilityOfElementLocated(campoNickname));
        inputNome.clear();
        inputNome.sendKeys(nickname);
        pausaHumana(600);

        WebElement btnJogar = wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobot));
        btnJogar.click();
        pausaHumana(1200);
    }

    /**
     * Verifica se a grelha do próprio jogador está visível no ecrã.
     *
     * @return {@code true} se a grelha própria estiver apresentada; {@code false} caso contrário.
     */
    public boolean isGrelhaPropriaVisivel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(grelhaPropria)).isDisplayed();
    }

    /**
     * Verifica se a grelha do adversário está visível no ecrã.
     *
     * @return {@code true} se a grelha do adversário estiver apresentada; {@code false} caso contrário.
     */
    public boolean isGrelhaAdversarioVisivel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(grelhaAdversario)).isDisplayed();
    }

    /**
     * Conta o número total de quadrículas existentes na grelha do jogador.
     *
     * @return Número de quadrículas na grelha própria (esperado: 100).
     */
    public int contarCelulasGrelhaPropria() {
        List<WebElement> celulas = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(celulasGrelhaPropria));
        return celulas.size();
    }

    /**
     * Conta o número total de quadrículas existentes na grelha do adversário.
     *
     * @return Número de quadrículas na grelha do adversário (esperado: 100).
     */
    public int contarCelulasGrelhaAdversario() {
        List<WebElement> celulas = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(celulasGrelhaAdversario));
        return celulas.size();
    }

    /**
     * Simula o tempo de reação de um utilizador humano entre ações na interface.
     *
     * @param milissegundos Duração da pausa em milissegundos.
     */
    private void pausaHumana(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
