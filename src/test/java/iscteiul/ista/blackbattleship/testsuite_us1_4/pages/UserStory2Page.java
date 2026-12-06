package iscteiul.ista.blackbattleship.testsuite_us1_4.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.Selenide.switchTo;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object Class (Selenide + Page Factory) para a US-02.
 * Valida o posicionamento automático da frota (17 quadrículas) e o arranque da fase de combate.
 */
public class UserStory2Page {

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
     * Inicia uma nova partida contra o robot para validar a frota gerada automaticamente.
     *
     * @param nickname Nome do jogador.
     */
    public void iniciarNovaPartida(String nickname) {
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
        sleep(1000);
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
     * Conta as quadrículas ocupadas por navios na grelha própria.
     *
     * @return Total de quadrículas com navios (esperado: 17).
     */
    public int contarQuadriculasComNavios() {
        ElementsCollection celulas = obterGrelhas10x10().get(0).$$("td");
        int totalPorClasse = 0;
        Map<String, Integer> frequenciaClasses = new HashMap<>();

        for (SelenideElement celula : celulas) {
            String html = celula.getAttribute("outerHTML");
            String htmlLower = html != null ? html.toLowerCase() : "";
            if (htmlLower.contains("ship") || htmlLower.contains("boat")
                    || htmlLower.contains("occupied") || htmlLower.contains("vessel")) {
                totalPorClasse++;
            }
            String cls = String.valueOf(celula.getAttribute("class"));
            frequenciaClasses.put(cls, frequenciaClasses.getOrDefault(cls, 0) + 1);
        }

        if (totalPorClasse > 0) {
            return totalPorClasse;
        }

        int maxFreq = 0;
        for (int count : frequenciaClasses.values()) {
            if (count > maxFreq) {
                maxFreq = count;
            }
        }
        return 100 - maxFreq;
    }

    /**
     * Confirma se a grelha do adversário está visível e ativa para combate.
     *
     * @return {@code true} se a fase de combate estiver ativa.
     */
    public boolean isFaseCombateAtiva() {
        List<SelenideElement> grelhas = obterGrelhas10x10();
        return grelhas.size() >= 2 && grelhas.get(1).isDisplayed();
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
