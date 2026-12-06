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
 * Verifica a colocação automática dos 5 navios (17 quadrículas) na grelha do jogador.
 */
public class UserStory2 {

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
     * Construtor da Page Object Class UserStory2.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    /**
     * Acede ao PaperGames Battleship e inicia uma nova partida contra o robot.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarNovaPartida(String nickname) {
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
        pausaHumana(1000);
    }

    /**
     * Conta o número de quadrículas ocupadas por navios na grelha própria no início da partida.
     *
     * @return Total de quadrículas com navios (esperado: 17, correspondente a navios de 5, 4, 3, 3 e 2).
     */
    public int contarQuadrículasComNavios() {
        WebElement grelhaPropria = driver.findElements(grelhasJogo).get(0);
        List<WebElement> celulas = grelhaPropria.findElements(By.tagName("td"));

        int totalNavios = 0;
        for (WebElement celula : celulas) {
            String classes = celula.getAttribute("class");
            boolean temClasseNavio = classes != null && classes.toLowerCase().contains("ship");
            boolean temElementoFilho = !celula.findElements(By.xpath("./*")).isEmpty();
            if (temClasseNavio || temElementoFilho) {
                totalNavios++;
            }
        }
        return totalNavios;
    }

    /**
     * Verifica se a grelha do adversário está pronta para receber disparos (fase de combate ativa).
     *
     * @return {@code true} se a grelha do adversário estiver visível e interativa.
     */
    public boolean isFaseCombateAtiva() {
        List<WebElement> tabelas = driver.findElements(grelhasJogo);
        return tabelas.size() >= 2 && tabelas.get(1).isDisplayed();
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