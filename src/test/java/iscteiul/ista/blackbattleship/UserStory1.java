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
 * Page Object Class correspondente à US-01 (Visualização das Grelhas de Jogo 10x10).
 * Encapsula a navegação para o PaperGames Battleship, aceitação de cookies,
 * configuração de partida contra robot e inspeção das duas grelhas 10x10.
 */
public class UserStory1 {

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
     * Construtor da Page Object Class UserStory1.
     *
     * @param driver Instância ativa do {@link WebDriver}.
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Pausa a execução para simular o ritmo de interação humano e permitir observar o browser.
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
     * Abre a página principal do PaperGames Battleship e aceita o aviso de cookies.
     */
    public void abrirPaginaPrincipal() {
        driver.get(URL_JOGO);
        pausaHumana(2000);
        aceitarCookies();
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
     * Inicia uma partida contra o robot, preenchendo o nickname e confirmando a frota.
     *
     * @param nickname Nome de utilizador a apresentar na partida.
     */
    public void iniciarPartidaContraRobot(String nickname) {
        WebElement btnRobot = wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobot));
        btnRobot.click();
        pausaHumana(1000);

        preencherNicknameSeVisivel(nickname);

        // Caso abra uma segunda janela (ex.: escolha de dificuldade), confirma
        clicarSeExistir(botaoModalConfirmar);
        pausaHumana(1000);

        // Confirma o posicionamento da frota ("Ready") na sala de jogo
        clicarSeExistir(botaoReady);
        pausaHumana(1500);
    }

    /**
     * Devolve apenas as tabelas visíveis que representam grelhas 10x10 (100 quadrículas {@code <td>}).
     *
     * @return Lista das grelhas 10x10 ativas no ecrã.
     */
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
     * Verifica se as duas grelhas 10x10 (própria e do adversário) estão visíveis simultaneamente.
     *
     * @return {@code true} se existirem pelo menos duas grelhas 10x10 visíveis no ecrã.
     */
    public boolean estaoAmbasGrelhasVisiveis() {
        wait.until(d -> {
            clicarSeExistir(botaoReady);
            return obterGrelhas10x10().size() >= 2;
        });
        List<WebElement> grelhas = obterGrelhas10x10();
        return grelhas.size() >= 2 && grelhas.get(0).isDisplayed() && grelhas.get(1).isDisplayed();
    }

    /**
     * Conta o número de quadrículas (células {@code <td>}) na grelha 10x10 do próprio jogador.
     *
     * @return Total de quadrículas na grelha própria (esperado: 100).
     */
    public int contarCelulasGrelhaPropria() {
        List<WebElement> grelhas = obterGrelhas10x10();
        return grelhas.get(0).findElements(By.tagName("td")).size();
    }

    /**
     * Conta o número de quadrículas (células {@code <td>}) na grelha 10x10 do adversário.
     *
     * @return Total de quadrículas na grelha do adversário (esperado: 100).
     */
    public int contarCelulasGrelhaAdversario() {
        List<WebElement> grelhas = obterGrelhas10x10();
        return grelhas.get(1).findElements(By.tagName("td")).size();
    }

    /**
     * Procura o campo de texto visível no modal do nickname, preenche-o e clica no botão de confirmação.
     *
     * @param nickname Nome do jogador.
     */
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
                // Ignora campos ocultos em segundo plano
            }
        }
    }

    /**
     * Clica num elemento apenas se este estiver presente, visível e clicável.
     *
     * @param localizador Seletor {@link By} do elemento opcional.
     * @return {@code true} se conseguiu clicar num elemento; {@code false} caso contrário.
     */
    private boolean clicarSeExistir(By localizador) {
        List<WebElement> elementos = driver.findElements(localizador);
        for (WebElement el : elementos) {
            try {
                if (el.isDisplayed() && el.isEnabled()) {
                    el.click();
                    return true;
                }
            } catch (WebDriverException ignored) {
                // Ignora elementos tapados por overlays e tenta o seguinte
            }
        }
        return false;
    }
}