package iscteiul.ista.blackbattleship.testsuite_us1_4.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.Selenide.switchTo;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object Class (Selenide + Page Factory) para a US-04.
 * Valida a manutenção do turno e disparo extra consecutivo após atingir um navio inimigo.
 */
public class UserStory4Page {

    /** URL oficial do jogo de Batalha Naval. */
    public static final String URL_JOGO = "https://papergames.io/en/battleship";
    private final Set<Integer> indicesDisparados = new HashSet<>();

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
     * Inicia uma partida contra o robot para validar a regra do turno extra.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarPartida(String nickname) {
        open(URL_JOGO);
        sleep(1500);
        aceitarCookies();

        botaoJogarRobot.shouldBe(visible, enabled).click();
        sleep(1000);

        preencherNicknameSeVisivel(nickname);
        clicarPrimeiroVisivel(botoesModalConfirmar);
        sleep(1000);

        for (int tentativa = 0; tentativa < 15; tentativa++) {
            clicarPrimeiroVisivel(botoesReady);
            if (obterGrelhas10x10().size() >= 2) {
                break;
            }
            sleep(800);
        }
        sleep(1200);
    }

    /**
     * Procura e aceita o banner de consentimento de cookies.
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
     * Efetua disparos até acertar numa quadrícula com navio adversário.
     *
     * @return {@code true} se conseguiu acertar num navio inimigo.
     */
    public boolean dispararAteAcertarNavio() {
        int idx = 0;
        while (idx < 100) {
            ElementsCollection celulas = obterGrelhas10x10().get(1).$$("td");
            SelenideElement alvo = celulas.get(idx);

            String antes = alvo.getAttribute("class") + "|" + alvo.getAttribute("innerHTML");
            alvo.click();
            sleep(900);

            String depois = alvo.getAttribute("class") + "|" + alvo.getAttribute("innerHTML");
            if (antes.equals(depois)) {
                // Caso o robot ainda esteja a jogar, aguarda e repete o disparo na mesma posição
                sleep(1000);
                continue;
            }

            indicesDisparados.add(idx);
            String depoisLower = depois.toLowerCase();

            boolean ehAgua = depoisLower.contains("miss") || depoisLower.contains("water");
            boolean ehAcerto = depoisLower.contains("hit") || depoisLower.contains("fire")
                    || depoisLower.contains("ship") || depoisLower.contains("explosion")
                    || depoisLower.contains("danger") || depoisLower.contains("cross");

            if (ehAcerto && !ehAgua) {
                return true;
            }

            // Aguarda a vez do robot após disparo na água
            sleep(1200);
            idx++;
        }
        return false;
    }

    /**
     * Efetua um disparo consecutivo imediato após um disparo certeiro.
     *
     * @return {@code true} se o disparo extra foi aceite e alterou a quadrícula alvo.
     */
    public boolean efetuarDisparoExtraImediato() {
        ElementsCollection celulas = obterGrelhas10x10().get(1).$$("td");
        for (int idx = 0; idx < celulas.size(); idx++) {
            if (!indicesDisparados.contains(idx)) {
                SelenideElement proximoAlvo = celulas.get(idx);
                String antes = proximoAlvo.getAttribute("class") + "|" + proximoAlvo.getAttribute("innerHTML");
                proximoAlvo.click();
                sleep(900);
                String depois = proximoAlvo.getAttribute("class") + "|" + proximoAlvo.getAttribute("innerHTML");
                return !antes.equals(depois);
            }
        }
        return false;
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
