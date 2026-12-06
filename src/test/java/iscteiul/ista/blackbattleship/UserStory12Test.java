package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da US-12: ao escolher "Jogar com um amigo" é gerada uma
 * hiperligação única de convite para a partida privada.
 * <p>
 * Usa apenas métodos da Page Object Class {@link UserStory12}.
 */
public class UserStory12Test {

    /** Formato esperado do link: https://papergames.io/en/r/{código}/{número}. */
    private static final String INVITE_LINK_PATTERN = "https://papergames\\.io/en/r/[A-Za-z0-9_-]+/\\d+";

    private WebDriver driver;
    private UserStory12 page;

    /** Abre o Chrome com o mesmo tamanho de janela da gravação (1550x830). */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1550, 830));
        page = new UserStory12(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário: clicar em "Jogar com um amigo" e verificar que aparece um link de
     * convite com o formato de uma sala privada.
     */
    @Test
    @DisplayName("US-12: jogar com um amigo gera um link de convite")
    public void playWithFriendGeneratesInviteLink() {
        page.open();
        page.pause(2000);
        page.playWithFriend();
        page.waitForInviteLink();
        page.pause(1000);

        String link = page.getInviteLink();
        assertTrue(link.matches(INVITE_LINK_PATTERN),
                "O link de convite devia ter o formato de uma sala privada, mas foi: " + link);
    }
}