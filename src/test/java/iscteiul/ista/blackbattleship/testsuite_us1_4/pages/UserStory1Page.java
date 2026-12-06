package iscteiul.ista.blackbattleship.testsuite_us1_4.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.Selenide.switchTo;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object Class (Selenide + Page Factory) para a US-01.
 * Valida a visualização simultânea das duas grelhas de jogo 10x10 no PaperGames Battleship.
 */
public class UserStory1Page {

    /** URL oficial do jogo de Batalha Naval. */
    public static final String URL_JOGO = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//button[contains(@class, 'fc-cta-consent') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'aceitar')]")
    private ElementsCollection botoesCookies;

    @FindBy(xpath = "//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'robot')]")
    private SelenideElement botaoJogarRobot;

    @FindBy(css = "input[type='text']")
    private ElementsCollection camposNickname;

    @FindBy(xpath = "//div[contains(@class,'cdk-overlay-pane') or contains(@class,'modal-dialog')]//button[not(contains(@class,'close')) and normalize-space()!='' and normalize-space()!='×']")
    private ElementsCollection botoesModalConfirmar;

    @FindBy(xpath = "//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'ready') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'start') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'pronto')]")
    private ElementsCollection botoesReady;

    @FindBy(css = "table")
    private ElementsCollection todasTabelas;

    /**
     * Abre a página principal do jogo e aceita o aviso de cookies.
     */
    public void abrirPaginaPrincipal() {
        open(URL_JOGO);
        sleep(1500);
        aceitarCookies();
    }

    /**
     * Procura e aceita o banner de consentimento de cookies na página principal ou em iframes.
     */
    public void aceitarCookies() {
        if (clicarPrimeiroVisivel(botoesCookies)) {
            sleep(800);
            return;
        }
        for (SelenideElement frame : $$("iframe")) {
            try {
                switchTo().frame(frame);
                if (clicarPrimeiroVisivel(botoesCookies)) {
                    switchTo().defaultContent();
                    sleep(800);
                    return;
                }
            } catch (Throwable ignored) {
            } finally {
                switchTo().defaultContent();
            }
        }
    }

    /**
     * Inicia uma partida contra o robot, introduzindo o nickname e confirmando a frota.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarPartidaContraRobot(String nickname) {
        botaoJogarRobot.shouldBe(visible, enabled).click();
        sleep(1000);

        preencherNicknameSeVisivel(nickname);
        clicarPrimeiroVisivel(botoesModalConfirmar);
        sleep(1000);

        clicarPrimeiroVisivel(botoesReady);
        sleep(1500);
    }

    /**
     * Filtra apenas as tabelas visíveis com 100 quadrículas (10x10).
     *
     * @return Lista das grelhas 10x10 ativas.
     */
    private List<SelenideElement> obterGrelhas10x10() {
        List<SelenideElement> grelhas = new ArrayList<>();
        for (SelenideElement tabela : todasTabelas) {
            if (tabela.isDisplayed() && tabela.$$("td").size() == 100) {
                grelhas.add(tabela);
            }
        }
        return grelhas;
    }

    /**
     * Verifica se as duas grelhas 10x10 estão apresentadas simultaneamente.
     *
     * @return {@code true} se ambas as grelhas estiverem visíveis.
     */
    public boolean estaoAmbasGrelhasVisiveis() {
        for (int tentativa = 0; tentativa < 15; tentativa++) {
            clicarPrimeiroVisivel(botoesReady);
            if (obterGrelhas10x10().size() >= 2) {
                return true;
            }
            sleep(800);
        }
        return false;
    }

    /**
     * Conta o número de quadrículas da grelha própria.
     *
     * @return Total de células na grelha própria (esperado: 100).
     */
    public int contarCelulasGrelhaPropria() {
        return obterGrelhas10x10().get(0).$$("td").size();
    }

    /**
     * Conta o número de quadrículas da grelha do adversário.
     *
     * @return Total de células na grelha do adversário (esperado: 100).
     */
    public int contarCelulasGrelhaAdversario() {
        return obterGrelhas10x10().get(1).$$("td").size();
    }

    private void preencherNicknameSeVisivel(String nickname) {
        for (SelenideElement input : camposNickname) {
            try {
                if (input.isDisplayed() && input.isEnabled()) {
                    input.click();
                    input.setValue(nickname);
                    sleep(500);
                    clicarPrimeiroVisivel(botoesModalConfirmar);
                    sleep(1000);
                    return;
                }
            } catch (Throwable ignored) {
            }
        }
    }

    private boolean clicarPrimeiroVisivel(ElementsCollection colecao) {
        for (SelenideElement el : colecao) {
            try {
                if (el.isDisplayed() && el.isEnabled()) {
                    el.click();
                    return true;
                }
            } catch (Throwable ignored) {
            }
        }
        return false;
    }
}
