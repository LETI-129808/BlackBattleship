package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class correspondente à US-04 (Turno Extra por Disparo Certeiro).
 * Encapsula a lógica de disparos consecutivos quando o jogador acerta num navio adversário.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String URL_JOGO = "https://url-do-jogo-batalha-naval.example.com";

    // Localizadores CSS/XPath (ajustar conforme o DOM real da página)
    private final By campoNickname = By.cssSelector("input[name='nickname'], #nickname");
    private final By botaoJogarRobot = By.cssSelector("button.play-robot, #play-bot");
    private final By celulasAdversarioNaoReveladas = By.cssSelector("#opponent-board .cell:not(.hit):not(.miss), .opponent-grid td:not(.revealed)");
    private final By indicadorTurno = By.cssSelector("#turn-indicator, .turn-status");

    /**
     * Construtor da classe Page Object UserStory4.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Inicia a partida contra o robot.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarPartida(String nickname) {
        driver.get(URL_JOGO);
        pausaHumana(800);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(campoNickname));
        input.clear();
        input.sendKeys(nickname);
        wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobot)).click();
        pausaHumana(1200);
    }

    /**
     * Procura e dispara sobre quadrículas do adversário até acertar num navio (máximo 100 tentativas).
     *
     * @return {@code true} se conseguiu acertar num navio inimigo; {@code false} caso contrário.
     */
    public boolean dispararAteAcertarNavio() {
        for (int tentativa = 0; tentativa < 100; tentativa++) {
            esperarPeloTurnoDoJogador();
            List<WebElement> disponiveis = driver.findElements(celulasAdversarioNaoReveladas);
            if (disponiveis.isEmpty()) {
                break;
            }
            WebElement alvo = disponiveis.get(0);
            alvo.click();
            pausaHumana(700);

            String classes = alvo.getAttribute("class");
            if (classes != null && (classes.toLowerCase().contains("hit") || classes.toLowerCase().contains("fire"))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica se o turno continua a pertencer ao jogador atacante imediatamente após um acerto.
     *
     * @return {@code true} se a grelha adversária permanecer desbloqueada para novo disparo.
     */
    public boolean isTurnoDoJogadorAtivo() {
        List<WebElement> disponiveis = driver.findElements(celulasAdversarioNaoReveladas);
        WebElement turno = wait.until(ExpectedConditions.visibilityOfElementLocated(indicadorTurno));
        String textoTurno = turno.getText().toLowerCase();
        return !disponiveis.isEmpty() && (textoTurno.contains("tua vez") || textoTurno.contains("your turn") || !textoTurno.contains("adversário"));
    }

    /**
     * Efetua um disparo consecutivo imediato após um disparo certeiro.
     *
     * @return {@code true} se o disparo extra foi registado com sucesso.
     */
    public boolean efetuarDisparoConsecutivo() {
        List<WebElement> disponiveis = driver.findElements(celulasAdversarioNaoReveladas);
        if (disponiveis.isEmpty()) {
            return false;
        }
        WebElement proximoAlvo = disponiveis.get(0);
        String estadoAntes = proximoAlvo.getAttribute("class");
        proximoAlvo.click();
        pausaHumana(800);
        String estadoDepois = proximoAlvo.getAttribute("class");
        return estadoDepois != null && !estadoDepois.equals(estadoAntes);
    }

    /**
     * Aguarda caso o turno esteja temporariamente com o robot após uma jogada falhada.
     */
    private void esperarPeloTurnoDoJogador() {
        pausaHumana(600);
    }

    /**
     * Simula pausa humana entre ações na interface.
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
