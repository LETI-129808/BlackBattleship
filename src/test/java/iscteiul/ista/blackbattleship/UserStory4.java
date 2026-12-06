package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Page Object Class correspondente à US-04 (Turno Extra por Disparo Certeiro).
 * Encapsula a execução de disparos consecutivos sempre que o jogador atinge um navio adversário.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Set<Integer> indicesDisparados = new HashSet<>();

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
     * Construtor da Page Object Class UserStory4.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory4(WebDriver driver) {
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
     * Inicia uma partida contra o robot para validar a regra do turno extra.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarPartida(String nickname) {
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
     * Efetua disparos sequenciais até acertar numa quadrícula com navio inimigo.
     *
     * @return {@code true} se conseguiu acertar num navio adversário; {@code false} caso contrário.
     */
    public boolean dispararAteAcertarNavio() {
        for (int idx = 0; idx < 100; idx++) {
            WebElement grelhaAdversario = obterGrelhas10x10().get(1);
            List<WebElement> celulas = grelhaAdversario.findElements(By.tagName("td"));
            WebElement alvo = celulas.get(idx);

            String antes = alvo.getAttribute("class") + "|" + alvo.getAttribute("innerHTML");
            alvo.click();
            indicesDisparados.add(idx);
            pausaHumana(900);

            String depois = alvo.getAttribute("class") + "|" + alvo.getAttribute("innerHTML");
            String depoisLower = depois.toLowerCase();

            if (!antes.equals(depois) && (depoisLower.contains("hit") || depoisLower.contains("fire")
                    || depoisLower.contains("ship") || depoisLower.contains("explosion") || depoisLower.contains("danger"))) {
                return true;
            }

            pausaHumana(1200);
        }
        return false;
    }

    /**
     * Realiza um disparo consecutivo imediato (sem esperar pelo adversário) após um disparo certeiro.
     *
     * @return {@code true} se o disparo extra foi aceite e alterou o estado de uma nova quadrícula.
     */
    public boolean efetuarDisparoExtraImediato() {
        WebElement grelhaAdversario = obterGrelhas10x10().get(1);
        List<WebElement> celulas = grelhaAdversario.findElements(By.tagName("td"));

        for (int idx = 0; idx < celulas.size(); idx++) {
            if (!indicesDisparados.contains(idx)) {
                WebElement proximoAlvo = celulas.get(idx);
                String antes = proximoAlvo.getAttribute("class") + "|" + proximoAlvo.getAttribute("innerHTML");
                proximoAlvo.click();
                pausaHumana(900);
                String depois = proximoAlvo.getAttribute("class") + "|" + proximoAlvo.getAttribute("innerHTML");
                return !antes.equals(depois);
            }
        }
        return false;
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