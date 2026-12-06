### Grupo: TP01_LETI-3

Nome | Licenciatura | N.º de aluno | Conta Github
--- | --- | --- | ---
Tomás Santos | LETI | 98458 | LETI-98458
Tiago Cunha | LETI | 129808 | LETI-129808
Rui Alves | LTDIA | 130755 | LETI-130755

# Product Backlog — Battleship Online (Papergames.io)

Product Backlog estruturado em **Scrum User Stories** numeradas, elaborado a partir das regras, modos de jogo e funcionalidades da plataforma **Battleship Online** (`https://papergames.io/en/battleship`).

---

## Épico 1: Configuração de Tabuleiro e Mecânica Base de Combate

### US-01 — Visualização das Grelhas de Jogo (10x10)
* **Prioridade:** Must Have | **Estimativa:** 3 SP
* **User Story:** Enquanto **jogador**, pretendo visualizar duas grelhas de 10x10 quadrículas (100 posições cada) no ecrã de partida, para que consiga acompanhar o estado da minha frota e planear os disparos contra o adversário.
* **Critérios de Aceitação:**
  - [ ] O ecrã apresenta simultaneamente a grelha própria (com os navios visíveis) e a grelha do adversário (com os navios ocultos).
  - [ ] Cada grelha contém exatamente 10 linhas por 10 colunas (100 quadrículas selecionáveis).
  - [ ] A interface adapta-se de forma responsiva a navegadores de computador e dispositivos móveis.

### US-02 — Posicionamento Aleatório Automático da Frota
* **Prioridade:** Must Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador**, pretendo que a minha frota de 5 navios seja posicionada aleatoriamente na grelha no início da partida, para que possa começar a disparar de imediato sem perder tempo na fase de preparação.
* **Critérios de Aceitação:**
  - [ ] A frota gerada contém exatamente 5 navios com dimensões de 5, 4, 3, 3 e 2 quadrículas (totalizando 17 quadrículas).
  - [ ] Os navios são colocados na horizontal ou na vertical, sem sobreposições e integralmente dentro dos limites da grelha 10x10.
  - [ ] A partida inicia-se na fase de combate imediatamente após o emparelhamento dos dois jogadores.

### US-03 — Disparo por Turnos e Feedback Visual de Impacto
* **Prioridade:** Must Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador**, pretendo selecionar uma quadrícula na grelha do adversário durante o meu turno e receber feedback visual imediato do resultado, para que saiba se acertei num navio ou falhei o disparo.
* **Critérios de Aceitação:**
  - [ ] Apenas o jogador ativo pode efetuar disparos; a grelha fica bloqueada durante o turno do adversário.
  - [ ] Um disparo certeiro exibe um indicador visual de fogo na quadrícula atingida.
  - [ ] Um disparo falhado exibe um indicador visual de salpico de água na quadrícula selecionada.
  - [ ] Não é permitido disparar novamente sobre uma quadrícula já revelada.

### US-04 — Turno Extra por Disparo Certeiro
* **Prioridade:** Must Have | **Estimativa:** 3 SP
* **User Story:** Enquanto **jogador**, pretendo manter a minha vez de jogar sempre que acertar num navio adversário, para que possa encadear disparos e afundar embarcações de forma estratégica.
* **Critérios de Aceitação:**
  - [ ] Se o disparo atingir pelo menos uma quadrícula de um navio inimigo, o turno permanece com o jogador atacante.
  - [ ] A passagem de turno para o adversário ocorre apenas quando o disparo falha completamente (água).

### US-05 — Condição de Vitória e Fim de Partida
* **Prioridade:** Must Have | **Estimativa:** 3 SP
* **User Story:** Enquanto **jogador**, pretendo vencer automaticamente a partida assim que afundar todas as 17 quadrículas da frota adversária, para que o resultado seja apurado de forma justa e imediata.
* **Critérios de Aceitação:**
  - [ ] Quando todas as quadrículas de um navio são atingidas, o navio é assinalado como afundado.
  - [ ] O jogo termina assim que um dos jogadores atinge as 17 quadrículas da frota oponente, apresentando o ecrã de vitória ou derrota e opções para iniciar nova partida.

---

## Épico 2: Arsenal Especial e Sistema de Ofertas (Gifts)

### US-06 — Utilização de Míssil Simples Ilimitado
* **Prioridade:** Must Have | **Estimativa:** 2 SP
* **User Story:** Enquanto **jogador**, pretendo dispor de mísseis simples ilimitados que atingem 1 quadrícula por disparo, para que tenha sempre uma opção base de ataque disponível em qualquer turno.
* **Critérios de Aceitação:**
  - [ ] O míssil simples encontra-se selecionado por omissão em cada turno.
  - [ ] Atinge exatamente 1 quadrícula selecionada e não possui limite de utilizações por partida.

### US-07 — Utilização de Míssil Grande (Cruz de 5 Quadrículas)
* **Prioridade:** Must Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador**, pretendo iniciar cada partida com 2 mísseis grandes capazes de atingir uma área em cruz de 5 quadrículas, para que consiga cobrir zonas prováveis de ocultação de navios mais rapidamente.
* **Critérios de Aceitação:**
  - [ ] Cada jogador começa a partida com exatamente 2 unidades de míssil grande no seu inventário.
  - [ ] Ao disparar, o impacto afeta a quadrícula central selecionada e as 4 quadrículas ortogonalmente adjacentes (cima, baixo, esquerda e direita), respeitando os limites do tabuleiro 10x10.
  - [ ] Se qualquer uma das quadrículas atingidas contiver um navio inimigo, aplica-se a regra de turno extra.

### US-08 — Geração e Recolha de Ofertas (Gifts) no Tabuleiro
* **Prioridade:** Should Have | **Estimativa:** 8 SP
* **User Story:** Enquanto **jogador**, pretendo que surjam ofertas no tabuleiro após algumas jogadas de ambos os participantes e poder recolhê-las ao acertar-lhes com um míssil, para que obtenha armas especiais adicionais durante o combate.
* **Critérios de Aceitação:**
  - [ ] Após um número definido de turnos jogados por ambos os participantes, surgem ícones de ofertas em quadrículas livres do tabuleiro.
  - [ ] Ao disparar um míssil sobre uma quadrícula com uma oferta, o jogador recolhe-a e recebe aleatoriamente uma arma extra (míssil grande, chuva de mísseis ou míssil nuclear) no seu inventário.

### US-09 — Utilização de Chuva de Mísseis (Até 7 Disparos Aleatórios)
* **Prioridade:** Should Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador**, pretendo disparar a arma «Chuva de Mísseis» obtida através de ofertas para atingir até 7 quadrículas aleatórias da grelha inimiga, para que aumente a probabilidade de localizar navios dispersos.
* **Critérios de Aceitação:**
  - [ ] A arma fica disponível no inventário apenas após ser recolhida numa oferta.
  - [ ] Ao ser ativada, dispara até 7 impactos em quadrículas aleatórias ainda não reveladas da grelha adversária.

### US-10 — Utilização de Míssil Nuclear (Área de 13 Quadrículas)
* **Prioridade:** Should Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador**, pretendo lançar um «Míssil Nuclear» recolhido numa oferta para atingir uma área alargada de 13 quadrículas, para que consiga causar danos massivos numa região onde detetei presença inimiga.
* **Critérios de Aceitação:**
  - [ ] A arma fica disponível no inventário apenas após ser recolhida numa oferta.
  - [ ] Ao disparar sobre uma quadrícula alvo, o impacto abrange um padrão alargado de 13 quadrículas centradas no ponto escolhido (dentro dos limites do tabuleiro 10x10).

---

## Épico 3: Modos de Jogo, Emparelhamento e Torneios

### US-11 — Partida Online contra Jogador Aleatório (Matchmaking)
* **Prioridade:** Must Have | **Estimativa:** 8 SP
* **User Story:** Enquanto **jogador**, pretendo clicar em «Jogar online com um jogador aleatório» para ser emparelhado em tempo real com outro utilizador ativo, para que consiga disputar partidas competitivas a qualquer momento.
* **Critérios de Aceitação:**
  - [ ] O sistema coloca o jogador numa fila de emparelhamento e inicia a partida automaticamente assim que encontra um adversário.
  - [ ] Caso um jogador abandone ou perca a ligação durante um período prolongado, o sistema atribui a vitória ao adversário restante.

### US-12 — Partida Privada com Amigo via Hiperligação Partilhável
* **Prioridade:** Must Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador**, pretendo selecionar «Jogar com um amigo» para gerar uma hiperligação única de convite, para que um conhecido entre na partida com um único clique e sem necessidade de criar conta.
* **Critérios de Aceitação:**
  - [ ] O botão gera um URL exclusivo associado à sala privada e permite copiá-lo facilmente.
  - [ ] A partida inicia-se automaticamente assim que o convidado acede à hiperligação, sem exigir autenticação a nenhum dos dois jogadores.

### US-13 — Partida Individual contra o Robô (IA)
* **Prioridade:** Must Have | **Estimativa:** 8 SP
* **User Story:** Enquanto **jogador**, pretendo selecionar «Jogar contra o robô» para enfrentar um adversário controlado por inteligência artificial, para que possa treinar táticas ou jogar offline/sem tempo de espera a qualquer hora.
* **Critérios de Aceitação:**
  - [ ] A partida inicia-se instantaneamente sem fila de espera.
  - [ ] O robô executa jogadas válidas respeitando todas as regras do jogo (incluindo turno extra em caso de acerto e utilização de armas especiais).

### US-14 — Participação no Torneio Diário Gratuito
* **Prioridade:** Should Have | **Estimativa:** 8 SP
* **User Story:** Enquanto **jogador**, pretendo inscrever-me e competir gratuitamente no torneio diário da plataforma, para que possa testar o meu desempenho contra vários jogadores num formato estruturado.
* **Critérios de Aceitação:**
  - [ ] O acesso ao torneio diário é gratuito e visível a partir da página principal do jogo.
  - [ ] Os resultados das partidas do torneio atualizam automaticamente a progressão e a pontuação do participante.

### US-15 — Criação e Gestão de Torneios Privados e Grupos
* **Prioridade:** Could Have | **Estimativa:** 8 SP
* **User Story:** Enquanto **organizador de jogos**, pretendo criar torneios privados («Criar torneio»), partilhar a respetiva hiperligação com o meu grupo («Gruppo») e consultar os torneios em que participo («Os meus torneios»), para que organize competições entre amigos ou comunidades.
* **Critérios de Aceitação:**
  - [ ] O utilizador pode configurar um torneio privado e gerar uma ligação de convite para o seu grupo.
  - [ ] A secção «Os meus torneios» lista os torneios ativos e concluídos associados ao utilizador.

---

## Épico 4: Acesso, Conta de Utilizador, Classificações e Monetização

### US-16 — Acesso Gratuito como Convidado (Guest) sem Registo
* **Prioridade:** Must Have | **Estimativa:** 3 SP
* **User Story:** Enquanto **visitante**, pretendo jogar gratuitamente no navegador em modo convidado sem preencher formulários de registo, para que experimente o jogo sem qualquer barreira de entrada.
* **Critérios de Aceitação:**
  - [ ] Todas as funcionalidades essenciais (jogar contra robô, jogar com amigo, jogar online e torneio diário) funcionam sem conta registada.
  - [ ] O sistema atribui uma sessão temporária ao visitante no navegador.

### US-17 — Autenticação e Registo de Conta (Login)
* **Prioridade:** Should Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador recorrente**, pretendo efetuar registo e início de sessão («Login»), para que o meu nome de utilizador, avatar, histórico de partidas e pontos de classificação fiquem associados de forma permanente ao meu perfil.
* **Critérios de Aceitação:**
  - [ ] O utilizador consegue autenticar-se a partir do cabeçalho da página.
  - [ ] O perfil autenticado apresenta o nome de utilizador, avatar personalizado e pontuação acumulada nas tabelas classificativas.

### US-18 — Consulta de Tabelas Classificativas (Diária e Geral de 30 Dias / ELO)
* **Prioridade:** Should Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador competitivo**, pretendo consultar a tabela classificativa diária (com contagem decrescente para o reinício) e o ranking geral dos últimos 30 dias (sistema RANKA / ELO), para que acompanhe a minha posição face aos melhores jogadores.
* **Critérios de Aceitação:**
  - [ ] A página exibe o top de jogadores do ranking diário com um temporizador em tempo real até ao reinício (`00:00:00`).
  - [ ] A página exibe a classificação geral dos últimos 30 dias com pontuação, avatar e opção «Ver tudo» (*See all*) para expandir a lista completa.

### US-19 — Experiência na Aplicação Móvel e Remoção de Anúncios
* **Prioridade:** Could Have | **Estimativa:** 5 SP
* **User Story:** Enquanto **jogador habitual**, pretendo aceder às ligações oficiais para descarregar a aplicação móvel (Google Play Store e App Store) ou subscrever a opção «Remover anúncios» («Shop» / «Pricing»), para que usufrua de uma experiência sem publicidade, com notificações em tempo real e acompanhamento detalhado do ranking ELO.
* **Critérios de Aceitação:**
  - [ ] A página disponibiliza ligações diretas para as lojas Google Play Store e Apple App Store.
  - [ ] A opção «Remover anúncios» permite ao utilizador autenticado eliminar a publicidade da interface após subscrição/compra.

---

## Épico 5: Conteúdo Educativo, Integração Externa e Comunidade

### US-20 — Consulta de Regras, Guias de Estratégia e Perguntas Frequentes (FAQ)
* **Prioridade:** Should Have | **Estimativa:** 2 SP
* **User Story:** Enquanto **novo jogador**, pretendo consultar na própria página do jogo as regras oficiais, táticas recomendadas (como disparo pelo centro e padrão em tabuleiro de xadrez) e perguntas frequentes, para que compreenda rapidamente as mecânicas e melhore a minha taxa de vitória.
* **Critérios de Aceitação:**
  - [ ] A página apresenta secções estruturadas com as regras, armas, dicas de estratégia e FAQ.
  - [ ] O conteúdo é legível diretamente abaixo da área de jogo sem interromper a navegação.

### US-21 — Integração do Jogo em Websites Externos via API
* **Prioridade:** Could Have | **Estimativa:** 8 SP
* **User Story:** Enquanto **programador ou gestor de website externo**, pretendo aceder à secção «Developers / API» («Integrar este jogo»), para que consiga incorporar o jogo de Batalha Naval da Papergames no meu próprio portal.
* **Critérios de Aceitação:**
  - [ ] A página disponibiliza o botão «Integrar este jogo» e ligações para a documentação de API/Developers.
  - [ ] Os parceiros externos conseguem embutir a instância jogável conforme os termos de serviço da plataforma.

### US-22 — Definições, Moderação de Conteúdos e Navegação no Catálogo de Jogos
* **Prioridade:** Could Have | **Estimativa:** 3 SP
* **User Story:** Enquanto **utilizador da plataforma**, pretendo ajustar definições de jogo («Settings»), consultar políticas de moderação de conteúdos e navegar rapidamente para outros jogos de tabuleiro do catálogo (como Quatro em Linha, Gomoku ou Jogo do Galo), para que personalize a minha experiência e explore outros títulos da plataforma.
* **Critérios de Aceitação:**
  - [ ] O menu de navegação e o rodapé dão acesso direto a outros jogos do catálogo, definições, política de privacidade, termos e moderação de conteúdos.

---

## Resumo Quantitativo do Backlog

| Épico | Nº de User Stories | Total de Story Points | Foco Principal |
| :--- | :---: | :---: | :--- |
| **1. Tabuleiro e Mecânica Base** | 5 (US-01 a US-05) | 19 SP | Grelha 10x10, frota aleatória, turnos e vitória |
| **2. Arsenal Especial e Ofertas** | 5 (US-06 a US-10) | 25 SP | Mísseis (simples, grande, chuva, nuclear) e *gifts* |
| **3. Modos de Jogo e Torneios** | 5 (US-11 a US-15) | 37 SP | Online aleatório, amigo por ligação, robô e torneios |
| **4. Conta, Ranking e Monetização** | 4 (US-16 a US-19) | 18 SP | Modo convidado, login, rankings diário/30 dias e apps |
| **5. Guias, API e Ecossistema** | 3 (US-20 a US-22) | 13 SP | Estratégia/FAQ, API de integração e catálogo |
| **Total Geral** | **22 User Stories** | **112 SP** | **Produto Completo (MVP + Evolução)** |
