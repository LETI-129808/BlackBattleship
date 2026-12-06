package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Page Object Class correspondente à US-02 (Posicionamento Aleatório Automático da Frota).
 * Verifica a colocação automática dos 5 navios (17 quadrículas) na grelha do jogador.
 */
public class UserStory2 {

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
     * Construtor da Page Object Class UserStory2.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory2(WebDriver driver) {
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
     * Acede ao PaperGames Battleship e inicia uma nova partida contra o robot.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarNovaPartida(String nickname) {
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
        pausaHumana(1000);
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
     * Conta o número de quadrículas ocupadas por navios na grelha própria no início da partida.
     *
     * @return Total de quadrículas com navios (esperado: 17, correspondente a navios de 5, 4, 3, 3 e 2).
     */
    public int contarQuadriculasComNavios() {
        WebElement grelhaPropria = obterGrelhas10x10().get(0);
        List<WebElement> celulas = grelhaPropria.findElements(By.tagName("td"));

        int totalPorClasse = 0;
        Map<String, Integer> frequenciaClasses = new HashMap<>();

        for (WebElement celula : celulas) {
            String html = celula.getAttribute("outerHTML");
            String htmlLower = html != null ? html.toLowerCase() : "";
            if (htmlLower.contains("ship") || htmlLower.contains("boat")
                    || htmlLower.contains("occupied") || htmlLower.contains("vessel")) {
                totalPorClasse++;
            }
            String cls = String.valueOf(celula.getAttribute("class"));
            frequenciaClasses.put(cls, frequenciaClasses.getOrDefault(cls, 0) + 1);
        }

        if (totalPorClasse > 0) {
            return totalPorClasse;
        }

        int maxFreq = 0;
        for (int count : frequenciaClasses.values()) {
            if (count > maxFreq) {
                maxFreq = count;
            }
        }
        return 100 - maxFreq;
    }

    /**
     * Verifica se a grelha do adversário está pronta para receber disparos (fase de combate ativa).
     *
     * @return {@code true} se a grelha 10x10 do adversário estiver visível e interativa.
     */
    public boolean isFaseCombateAtiva() {
        List<WebElement> grelhas = obterGrelhas10x10();
        return grelhas.size() >= 2 && grelhas.get(1).isDisplayed();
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