package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da US-20: a página do jogo apresenta secções com as regras,
 * as ofertas (gifts) e as armas, legíveis por baixo da área de jogo.
 * <p>
 * Usa apenas métodos da Page Object Class {@link UserStory20}.
 */
public class UserStory20Test {

    private WebDriver driver;
    private UserStory20 page;

    /** Abre o Chrome com o mesmo tamanho de janela da gravação (550x692). */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(550, 692));
        page = new UserStory20(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário: abrir o jogo, descer até ao conteúdo informativo e verificar os
     * títulos e as frases-chave das secções de regras, ofertas e armas.
     */
    @Test
    @DisplayName("US-20: página apresenta regras, ofertas e armas")
    public void pageShowsRulesGiftsAndWeapons() {
        page.open();
        page.pause(2000);
        page.scrollToContent();
        page.pause(1000);

        assertAll(
                () -> assertEquals("Rules of Battleship game online", page.getRulesTitle()),
                () -> assertTrue(page.getRulesText().contains("10x10 grid"),
                        "As regras deviam referir a grelha 10x10"),
                () -> assertEquals("Gifts", page.getGiftsTitle()),
                () -> assertTrue(page.getGiftsText().contains("gifts may pop up"),
                        "A secção de ofertas devia explicar que surgem no tabuleiro"),
                () -> assertEquals("Weapons", page.getWeaponsTitle()),
                () -> assertTrue(page.getWeaponsText().contains("Simple missile"), "Faltou o míssil simples"),
                () -> assertTrue(page.getWeaponsText().contains("Big missile"), "Faltou o míssil grande"),
                () -> assertTrue(page.getWeaponsText().contains("Missile rain"), "Faltou a chuva de mísseis"),
                () -> assertTrue(page.getWeaponsText().contains("Nuclear missile"), "Faltou o míssil nuclear"),
                () -> assertTrue(page.getPlayTitle().contains("Play Battleship online"),
                        "Faltou o título da secção final")
        );
    }
}