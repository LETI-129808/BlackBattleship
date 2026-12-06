package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Page Test Class da US-06: um disparo com o míssil simples (selecionado por
 * omissão) altera o estado da quadrícula atingida.
 * <p>
 * Usa apenas métodos da Page Object Class {@link UserStory6}.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 page;

    /** Abre o Chrome com o mesmo tamanho de janela da gravação (1550x830). */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1550, 830));
        page = new UserStory6(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário: iniciar partida contra o robô, disparar uma vez com o míssil simples
     * e verificar que a quadrícula visada mudou de estado.
     */
    @Test
    @DisplayName("US-06: disparo com míssil simples altera a quadrícula visada")
    public void simpleMissileChangesTargetCell() {
        page.open();
        page.pause(2000);
        page.playAgainstRobot();
        page.pause(1000);
        page.waitForTargetCell();
        page.pause(1000);

        String before = page.getTargetCellSnapshot();
        page.fireAtTargetCell();
        page.waitUntilTargetCellChanges(before);
        page.pause(1000);

        assertNotEquals(before, page.getTargetCellSnapshot(),
                "A quadrícula devia mudar de estado depois do disparo");
    }
}