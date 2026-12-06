package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à US-03 (Disparo por Turnos e Feedback Visual de Impacto).
 * Encapsula os disparos sobre a grelha adversária e a leitura do feedback visual (fogo ou água).
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String URL_JOGO = "https://url-do-jogo-batalha-naval.example.com";

    // Localizadores CSS/XPath (ajustar conforme o DOM real da página)
    private final By campoNickname = By.cssSelector("input[name='nickname'], #nickname");
    private final By botaoJogarRobot = By.cssSelector("button.play-robot, #play-bot");
    private final By primeiraCelulaAdversario = By.cssSelector("#opponent-board .cell:first-child, .opponent-grid td[data-row='0'][data-col='0']");

    /**
     * Construtor da classe Page Object UserStory3.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Inicia uma partida contra o robot para preparar o cenário de disparo.
     *
     * @param nickname Nome do jogador.
     */
    public void prepararPartida(String nickname) {
        driver.get(URL_JOGO);
        pausaHumana(800);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(campoNickname));
        input.clear();
        input.sendKeys(nickname);
        wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobot)).click();
        pausaHumana(1200);
    }

    /**
     * Dispara sobre a primeira quadrícula da grelha do adversário e devolve as classes CSS resultantes.
     *
     * @return Atributo {@code class} da quadrícula após o disparo (contendo indicador de fogo/acerto ou água/falha).
     */
    public String dispararNaPrimeiraCelulaAdversario() {
        WebElement celula = wait.until(ExpectedConditions.elementToBeClickable(primeiraCelulaAdversario));
        celula.click();
        pausaHumana(1000);
        return celula.getAttribute("class");
    }

    /**
     * Tenta clicar novamente numa quadrícula já revelada para validar que o estado não muda.
     *
     * @return Atributo {@code class} da quadrícula após a segunda tentativa de clique.
     */
    public String tentarDispararNovamenteNaMesmaCelula() {
        WebElement celula = wait.until(ExpectedConditions.presenceOfElementLocated(primeiraCelulaAdversario));
        celula.click();
        pausaHumana(800);
        return celula.getAttribute("class");
    }

    /**
     * Verifica se o atributo CSS da quadrícula apresenta feedback visual de acerto (hit/fire) ou água (miss/water).
     *
     * @param classesCss String com as classes CSS da quadrícula.
     * @return {@code true} se existir feedback visual válido; {@code false} caso contrário.
     */
    public boolean temFeedbackVisualValido(String classesCss) {
        if (classesCss == null) {
            return false;
        }
        String lower = classesCss.toLowerCase();
        return lower.contains("hit") || lower.contains("fire")
                || lower.contains("miss") || lower.contains("water")
                || lower.contains("revealed");
    }

    /**
     * Simula pausa humana entre ações.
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
