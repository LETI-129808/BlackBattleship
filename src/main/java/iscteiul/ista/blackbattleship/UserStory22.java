package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Page Object Class da US-22 (Definições, Moderação de Conteúdos e Navegação no
 * Catálogo de Jogos), na parte que diz respeito ao rodapé e à ligação para outro
 * jogo do catálogo (Tic Tac Toe).
 * <p>
 * Contém apenas as operações sobre a página (localizadores CSS e interações).
 * As asserções ficam na classe {@link UserStory22Test}.
 * <p>
 * Os localizadores vêm da gravação feita no Selenium IDE (UserStoryTest22).
 */
public class UserStory22 {

    /** URL da página do jogo. */
    private static final String URL = "https://papergames.io/en/battleship";

    /** Texto de copyright do rodapé (passo 9 da gravação). */
    private static final By FOOTER_TEXT = By.cssSelector(".text-lg-start > .text-center");

    /** Ligação "Tic Tac Toe" do rodapé (passos 10 e 11 da gravação). */
    private static final By TIC_TAC_TOE_LINK =
            By.cssSelector(".col-md-6:nth-child(1) > div:nth-child(3) > .text-reset");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * @param driver instância do WebDriver criada pela classe de testes
     */
    public UserStory22(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página do jogo. */
    public void open() {
        driver.get(URL);
    }

    /** Desce a página até ao rodapé. */
    public void scrollToFooter() {
        WebElement footer = wait.until(ExpectedConditions.presenceOfElementLocated(FOOTER_TEXT));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", footer);
    }

    /** @return texto de copyright do rodapé */
    public String getFooterText() {
        return textOf(FOOTER_TEXT);
    }

    /** @return texto da ligação para o Tic Tac Toe */
    public String getTicTacToeLinkText() {
        return textOf(TIC_TAC_TOE_LINK);
    }

    /** @return destino (href) da ligação para o Tic Tac Toe */
    public String getTicTacToeLinkHref() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(TIC_TAC_TOE_LINK));
        String href = link.getAttribute("href");
        return href == null ? "" : href;
    }

    /** @return URL da página atual */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Clica na ligação para o Tic Tac Toe.
     *
     * @return URL da página de destino (a nova, se a ligação abrir noutro separador)
     */
    public String clickTicTacToeLink() {
        Set<String> handlesBefore = driver.getWindowHandles();
        String urlBefore = driver.getCurrentUrl();
        wait.until(ExpectedConditions.elementToBeClickable(TIC_TAC_TOE_LINK)).click();
        wait.until(d -> d.getWindowHandles().size() > handlesBefore.size()
                || !d.getCurrentUrl().equals(urlBefore));
        if (driver.getWindowHandles().size() > handlesBefore.size()) {
            for (String handle : driver.getWindowHandles()) {
                if (!handlesBefore.contains(handle)) {
                    driver.switchTo().window(handle);
                }
            }
            wait.until(d -> !d.getCurrentUrl().equals("about:blank"));
        }
        return driver.getCurrentUrl();
    }

    private String textOf(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        return element.getAttribute("textContent").trim();
    }

    /**
     * Pausa curta para a execução se parecer com a de um humano.
     *
     * @param millis duração da pausa em milissegundos
     */
    public void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}