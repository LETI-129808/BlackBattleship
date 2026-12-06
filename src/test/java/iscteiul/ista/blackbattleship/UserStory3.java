package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object Class correspondente à US-03 (Disparo por Turnos e Feedback Visual de Impacto).
 * Encapsula a seleção de quadrículas na grelha adversária e a verificação do feedback visual.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL oficial do jogo de Batalha Naval no PaperGames. */
    public static final String URL_JOGO = "https://papergames.io/en/battleship";

    private final By botaoCookies = By.xpath(
            "//button[contains(@class, 'fc-cta-consent') " +
                    "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') " +
                    "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') " +
                    "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'aceitar')]"
    );
    private final By botaoJogarRobot = By.xpath("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'robot')]");
    private final By campoNickname = By.cssSelector("input[type='text']");
    private final By botaoModalConfirmar = By.xpath(
            "//div[contains(@class,'cdk-overlay-pane') or contains(@class,'modal-dialog')]" +
                    "//button[not(contains(@class,'close')) and normalize-space()!='' and normalize-space()!='×']"
    );
    private final By botaoReady = By.xpath(
            "//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'ready') " +
                    "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'start') " +
                    "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'pronto')]"
    );
    private final By grelhasJogo = By.cssSelector("table");

    /**
     * Construtor da Page Object Class UserStory3.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Pausa a execução para simular o ritmo de interação humano.
     *
     * @param milissegundos Duração da pausa em milissegundos.
     */
    public void pausaHumana(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Procura e aceita o banner de consentimento de cookies.
     */
    public void aceitarCookies() {
        try {
            WebDriverWait cookieWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement btn = cookieWait.until(ExpectedConditions.elementToBeClickable(botaoCookies));
            btn.click();
            pausaHumana(800);
        } catch (WebDriverException ignored) {
            clicarSeExistir(botaoCookies);
        }
    }

    /**
     * Prepara uma partida contra o robot para testar disparos na grelha inimiga.
     *
     * @param nickname Nome do jogador.
     */
    public void prepararPartida(String nickname) {
        driver.get(URL_JOGO);
        pausaHumana(2000);
        aceitarCookies();

        wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobot)).click();
        pausaHumana(1000);

        preencherNicknameSeVisivel(nickname);
        clicarSeExistir(botaoModalConfirmar);
        pausaHumana(1000);

        clicarSeExistir(botaoReady);
        wait.until(d -> {
            clicarSeExistir(botaoReady);
            return obterGrelhas10x10().size() >= 2;
        });
        pausaHumana(1200);
    }

    private List<WebElement> obterGrelhas10x10() {
        List<WebElement> todasTabelas = driver.findElements(grelhasJogo);
        List<WebElement> grelhasValidas = new ArrayList<>();
        for (WebElement tabela : todasTabelas) {
            if (tabela.isDisplayed() && tabela.findElements(By.tagName("td")).size() == 100) {
                grelhasValidas.add(tabela);
            }
        }
        return grelhasValidas;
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

    private WebElement obterPrimeiraCelulaAdversario() {
        WebElement grelhaAdversario = obterGrelhas10x10().get(1);
        return grelhaAdversario.findElements(By.tagName("td")).get(0);
    }

    private void preencherNicknameSeVisivel(String nickname) {
        List<WebElement> inputs = driver.findElements(campoNickname);
        for (WebElement input : inputs) {
            try {
                if (input.isDisplayed() && input.isEnabled()) {
                    input.click();
                    input.clear();
                    input.sendKeys(nickname);
                    pausaHumana(500);
                    clicarSeExistir(botaoModalConfirmar);
                    pausaHumana(1000);
                    return;
                }
            } catch (WebDriverException ignored) {
            }
        }
    }

    private boolean clicarSeExistir(By localizador) {
        List<WebElement> elementos = driver.findElements(localizador);
        for (WebElement el : elementos) {
            try {
                if (el.isDisplayed() && el.isEnabled()) {
                    el.click();
                    return true;
                }
            } catch (WebDriverException ignored) {
            }
        }
        return false;
    }
}