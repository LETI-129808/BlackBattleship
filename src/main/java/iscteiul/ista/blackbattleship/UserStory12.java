package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da US-12 (Partida Privada com Amigo via Hiperligação Partilhável).
 * <p>
 * Contém apenas as operações sobre a página (localizadores CSS e interações).
 * As asserções ficam na classe {@link UserStory12Test}.
 * <p>
 * Os localizadores vêm da gravação feita no Selenium IDE (UserStoryTest12).
 */
public class UserStory12 {

    /** URL da página do jogo. */
    private static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Jogar com um amigo" (passo 6 da gravação). */
    private static final By PLAY_WITH_FRIEND_BUTTON = By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");

    /** Texto do link de convite gerado (passo 9 da gravação). */
    private static final By INVITE_LINK_TEXT = By.cssSelector(".copy-text > span");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * @param driver instância do WebDriver criada pela classe de testes
     */
    public UserStory12(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página do jogo. */
    public void open() {
        driver.get(URL);
    }

    /** Clica no botão "Jogar com um amigo". */
    public void playWithFriend() {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_WITH_FRIEND_BUTTON)).click();
    }

    /** Espera até o link de convite estar visível. */
    public void waitForInviteLink() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(INVITE_LINK_TEXT));
    }

    /**
     * @return texto do link de convite gerado, sem espaços nas extremidades
     */
    public String getInviteLink() {
        return driver.findElement(INVITE_LINK_TEXT).getText().trim();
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