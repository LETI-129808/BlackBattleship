package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class correspondente à US-03 (Disparo por Turnos e Feedback Visual de Impacto).
 * Encapsula a seleção de quadrículas na grelha adversária e a verificação do feedback visual.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String URL_JOGO = "https://papergames.io/en/battleship";

    private final By botaoCookies = By.xpath("//button[contains(., 'Consent') or contains(., 'Accept') or contains(., 'Agree')]");
    private final By botaoJogarRobot = By.xpath("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'robot')]");
    private final By campoNickname = By.cssSelector("input[type='text']");
    private final By botaoConfirmarNickname = By.xpath("//button[@type='submit' or contains(., 'Continue') or contains(., 'Play') or contains(., 'Save')]");
    private final By botaoReady = By.xpath("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'ready') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'start')]");
    private final By grelhasJogo = By.cssSelector("table");

    /**
     * Construtor da Page Object Class UserStory3.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    /**
     * Prepara uma partida contra o robot para testar disparos na grelha inimiga.
     *
     * @param nickname Nome do jogador.
     */
    public void prepararPartida(String nickname) {
        driver.get(URL_JOGO);
        pausaHumana(1500);
        clicarSeExistir(botaoCookies);

        wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobot)).click();
        pausaHumana(1200);

        List<WebElement> inputs = driver.findElements(campoNickname);
        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
            inputs.get(0).clear();
            inputs.get(0).sendKeys(nickname);
            clicarSeExistir(botaoConfirmarNickname);
            pausaHumana(1200);
        }

        clicarSeExistir(botaoReady);
        wait.until(d -> d.findElements(grelhasJogo).size() >= 2);
        pausaHumana(1200);
    }

    /**
     * Obtém a assinatura visual atual (classes CSS e conteúdo HTML interno) da primeira quadrícula do adversário.
     *
     * @return Representação textual do estado visual da quadrícula.
     */
    public String obterEstadoVisualPrimeiraCelulaAdversario() {
        WebElement celula = obterPrimeiraCelulaAdversario();
        return celula.getAttribute("class") + "|" + celula.getAttribute("innerHTML");
    }

    /**
     * Clica na primeira quadrícula da grelha do adversário para efetuar um disparo.
     */
    public void clicarPrimeiraCelulaAdversario() {
        WebElement celula = obterPrimeiraCelulaAdversario();
        celula.click();
        pausaHumana(1200);
    }

    /**
     * Devolve a referência {@link WebElement} da primeira célula da grelha adversária.
     *
     * @return Primeira célula {@code <td>} da segunda tabela (grelha do adversário).
     */
    private WebElement obterPrimeiraCelulaAdversario() {
        WebElement grelhaAdversario = driver.findElements(grelhasJogo).get(1);
        return grelhaAdversario.findElements(By.tagName("td")).get(0);
    }

    private void clicarSeExistir(By localizador) {
        List<WebElement> elementos = driver.findElements(localizador);
        for (WebElement el : elementos) {
            if (el.isDisplayed() && el.isEnabled()) {
                el.click();
                break;
            }
        }
    }

    private void pausaHumana(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
