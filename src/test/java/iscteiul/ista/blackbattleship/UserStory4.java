package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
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

    public static final String URL_JOGO = "https://papergames.io/en/battleship";

    private final By botaoCookies = By.xpath("//button[contains(., 'Consent') or contains(., 'Accept') or contains(., 'Agree')]");
    private final By botaoJogarRobot = By.xpath("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'robot')]");
    private final By campoNickname = By.cssSelector("input[type='text']");
    private final By botaoConfirmarNickname = By.xpath("//button[@type='submit' or contains(., 'Continue') or contains(., 'Play') or contains(., 'Save')]");
    private final By botaoReady = By.xpath("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'ready') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'start')]");
    private final By grelhasJogo = By.cssSelector("table");

    /**
     * Construtor da Page Object Class UserStory4.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    /**
     * Inicia uma partida contra o robot para validar a regra do turno extra.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarPartida(String nickname) {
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
     * Efetua disparos sequenciais até acertar numa quadrícula com navio inimigo.
     *
     * @return {@code true} se conseguiu acertar num navio adversário; {@code false} caso contrário.
     */
    public boolean dispararAteAcertarNavio() {
        for (int idx = 0; idx < 100; idx++) {
            WebElement grelhaAdversario = driver.findElements(grelhasJogo).get(1);
            List<WebElement> celulas = grelhaAdversario.findElements(By.tagName("td"));
            WebElement alvo = celulas.get(idx);

            String antes = alvo.getAttribute("class") + "|" + alvo.getAttribute("innerHTML");
            alvo.click();
            indicesDisparados.add(idx);
            pausaHumana(900);

            String depois = alvo.getAttribute("class") + "|" + alvo.getAttribute("innerHTML");
            String depoisLower = depois.toLowerCase();

            // Se o disparo mudou a célula e indica acerto/fogo/navio revelado
            if (!antes.equals(depois) && (depoisLower.contains("hit") || depoisLower.contains("fire") || depoisLower.contains("ship"))) {
                return true;
            }

            // Aguarda a jogada do robot caso o tiro tenha ido à água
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
        WebElement grelhaAdversario = driver.findElements(grelhasJogo).get(1);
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