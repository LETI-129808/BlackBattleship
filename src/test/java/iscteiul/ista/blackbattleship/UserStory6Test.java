package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da US-06: o míssil simples vem selecionado por omissão e
 * atinge exatamente 1 quadrícula por disparo.
 * <p>
 * Usa apenas métodos da Page Object Class {@link UserStory6}.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 page;

    /** Abre o Chrome antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory6(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário: iniciar partida contra o robô, confirmar o míssil simples por omissão
     * e verificar que um disparo revela exatamente 1 quadrícula.
     */
    @Test
    @DisplayName("US-06: míssil simples atinge exatamente 1 quadrícula")
    public void simpleMissileHitsExactlyOneCell() {
        page.open();
        page.acceptCookiesIfPresent();
        page.pause(1000);
        page.playAgainstRobot();
        page.fillNicknameIfAsked("TesteUS06");
        page.waitForBattleStart();
        page.pause(1000);

        assertTrue(page.isSimpleMissileSelected(), "O míssil simples devia estar selecionado por omissão");
        assertEquals(0, page.countRevealedEnemyCells(), "Antes do disparo nenhuma quadrícula devia estar revelada");

        page.fireAtEnemyCell(44);
        page.waitForRevealedEnemyCells(1);
        page.pause(1000);

        assertEquals(1, page.countRevealedEnemyCells(), "O míssil simples devia atingir exatamente 1 quadrícula");
    }
}