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
 * Encapsula a navegação para o PaperGames Battleship, configuração de partida contra robot
 * e inspeção das duas grelhas 10x10.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL oficial do jogo de Batalha Naval no PaperGames. */
    public static final String URL_JOGO = "https://papergames.io/en/battleship";

    // Localizadores baseados na estrutura real do PaperGames
    private final By botaoCookies = By.xpath("//button[contains(., 'Consent') or contains(., 'Accept') or contains(., 'Agree')]");
    private final By botaoJogarRobot = By.xpath("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'robot')]");
    private final By campoNickname = By.cssSelector("input[type='text']");
    private final By botaoConfirmarNickname = By.xpath("//button[@type='submit' or contains(., 'Continue') or contains(., 'Play') or contains(., 'Save')]");
    private final By botaoReady = By.xpath("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'ready') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'start')]");
    private final By grelhasJogo = By.cssSelector("table");

    /**
     * Construtor da Page Object Class UserStory1.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    /**
     * Abre a página principal do PaperGames Battleship e aceita cookies caso o banner apareça.
     */
    public void abrirPaginaPrincipal() {
        driver.get(URL_JOGO);
        pausaHumana(1500);
        clicarSeExistir(botaoCookies);
    }

    /**
     * Inicia uma partida contra o robot, preenchendo o nickname e confirmando a frota se solicitado.
     *
     * @param nickname Nome de utilizador a apresentar na partida.
     */
    public void iniciarPartidaContraRobot(String nickname) {
        WebElement btnRobot = wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobot));
        btnRobot.click();
        pausaHumana(1200);

        List<WebElement> inputsNome = driver.findElements(campoNickname);
        if (!inputsNome.isEmpty() && inputsNome.get(0).isDisplayed()) {
            inputsNome.get(0).clear();
            inputsNome.get(0).sendKeys(nickname);
            pausaHumana(600);
            clicarSeExistir(botaoConfirmarNickname);
            pausaHumana(1200);
        }

        // Caso o jogo peça confirmação inicial da frota ("Ready"), clica para entrar em combate
        clicarSeExistir(botaoReady);
        pausaHumana(1500);
    }

    /**
     * Verifica se as duas grelhas (própria e do adversário) estão visíveis simultaneamente.
     *
     * @return {@code true} se existirem pelo menos duas grelhas visíveis no ecrã.
     */
    public boolean estaoAmbasGrelhasVisiveis() {
        wait.until(driver -> driver.findElements(grelhasJogo).size() >= 2);
        List<WebElement> tabelas = driver.findElements(grelhasJogo);
        return tabelas.get(0).isDisplayed() && tabelas.get(1).isDisplayed();
    }

    /**
     * Conta o número de quadrículas (células {@code <td>}) na grelha do próprio jogador.
     *
     * @return Total de quadrículas na grelha própria (esperado: 100).
     */
    public int contarCelulasGrelhaPropria() {
        List<WebElement> tabelas = driver.findElements(grelhasJogo);
        return tabelas.get(0).findElements(By.tagName("td")).size();
    }

    /**
     * Conta o número de quadrículas (células {@code <td>}) na grelha do adversário.
     *
     * @return Total de quadrículas na grelha do adversário (esperado: 100).
     */
    public int contarCelulasGrelhaAdversario() {
        List<WebElement> tabelas = driver.findElements(grelhasJogo);
        return tabelas.get(1).findElements(By.tagName("td")).size();
    }

    /**
     * Clica num elemento apenas se este estiver presente e visível na página.
     *
     * @param localizador Seletor {@link By} do elemento opcional.
     */
    private void clicarSeExistir(By localizador) {
        List<WebElement> elementos = driver.findElements(localizador);
        for (WebElement el : elementos) {
            if (el.isDisplayed() && el.isEnabled()) {
                el.click();
                break;
            }
        }
    }

    /**
     * Pausa a execução para simular o ritmo de interação humano e permitir observar o browser.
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