# Mesa Viva — RPG de mesa e ambientação

App web + APK Android (projetor) para jogar RPG de mesa de verdade:
mapa projetado, dados animados, ficha D&D de cada jogador e combate que
rola ataque, anima o efeito e desconta o dano sozinho.

> **Projeto e design:** veja [PROJETO.md](PROJETO.md) — conceito celular-controle + projetor-mesa, mesas/histórias persistentes, papéis, ficha D&D e prompt pronto para o StitchAI.

## Papéis na mesa (v0.3)
- **👑 Mestre** — cria e controla **monstros e NPCs**, troca o cenário,
  rola a iniciativa e avança os turnos. Pode editar qualquer ficha e
  entregar um personagem a um jogador (ou liberá-lo para ser assumido).
- **🧙 Jogador** — entra na sala, **cria a própria ficha** e controla
  **apenas o seu personagem**: mover no mapa, rolar dados, usar ataques,
  magias e habilidades. Não move nem edita personagem dos outros nem
  monstros/NPCs do mestre (pode ver as fichas).
- **📽️ Projetor** — só mostra: mapa, tokens, dados gigantes e efeitos.

Cada aparelho guarda a identidade do jogador: ao voltar à sala, o
personagem dele já vem selecionado. Um personagem por jogador na sala.

## Ficha e habilidades
- Ficha D&D editável pelo dono (mestre edita todas): nome, classe, raça,
  nível, PV, CA, deslocamento, atributos FOR/DES/CON/INT/SAB/CAR com
  modificadores automáticos e anotações.
- Cadastro completo de **ataques, magias/feitiços e habilidades**, cada um
  com: dado de dano (ex.: `2d6+3`, `8d6`, `1d8-1`), bônus de ataque,
  alcance (ex.: `1,5 m`, `18 m`), descrição, usos/slots e tipo de efeito.
- Ao usar: escolha a ação no cartão do personagem, toque no alvo —
  **d20 + bônus contra a CA**, animação conforme o efeito (corte, flecha,
  fogo, gelo, raio, arcano, sagrado, veneno, sombra, cura), dano rolado
  e descontado dos PV automaticamente. **Crítico dobra os dados** de dano;
  falha crítica erra. Fora de alcance, o app avisa e não deixa usar.
- Magia de cura restaura PV do aliado; habilidade sem dano é acionada em
  si. Usos/slots são consumidos e voltam no **descanso longo**
  (que também restaura os PV).

## Tela e resolução (v0.4)
Botão **🖥️** no topo abre os ajustes de tela, salvos por aparelho:
- **Formato do mapa**: preencher a tela, **16:9** (projetor), **4:3**
  (projetor antigo) ou **21:9 ultrawide** — com barras pretas, sem distorcer.
- **Escala da interface** (80–145%), **tamanho dos personagens** e
  **tamanho da grade** (mostrar/ocultar), nome/vida nos tokens.
- **Qualidade do desenho** (resolução de renderização) e **tela cheia**
  (botão ou tecla F).
- Layout automático por aparelho: celular em pé (barra de ações em grade
  3×2, cartão do personagem como folha inferior, gavetas em tela cheia),
  celular deitado, tablet, computador e ultrawide. Botões com alvo de
  toque de pelo menos 44px e respeito às áreas seguras (notch).

## Como jogar (3 passos)
1. **Crie a sala** — digite seu nome e um código de 5 letras; o mesmo
   código liga projetor, mestre e jogadores. Sem sala, o botão
   **▶ Jogar agora (demonstração)** entra como mestre neste aparelho.
2. **Projete o mapa** — no projetor Android instale `MesaViva.apk` (tela
   cheia, paisagem) ou abra a página e toque em **Projetor**, mesmo código.
3. **Jogue** — cada jogador cria a ficha (botão **Criar ficha**), cadastra
   ataques/magias e arrasta só o próprio personagem. O mestre adiciona
   monstros/NPCs prontos ou criados na hora.

## O que funciona
- **6 mapas desenhados em canvas**: taverna, masmorra, floresta, salão do
  castelo, caverna e navio — grade sutil, iluminação e vinheta.
- **18 retratos ilustrados em SVG** (12 classes D&D + goblin, ogro,
  esqueleto, lobo, dragão, NPC), nome, dono e barra de vida em cada token.
- **Dados d4–d100** com quantidade, bônus e vantagem: dado gigante animado
  na tela e no projetor, som, crítico/falha destacados.
- **Iniciativa** do mestre: rola para todos, ordena turnos, destaca quem
  está na vez, conta rodadas.
- **Sala por código em tempo real** (MQTT público, custo zero, sem conta):
  o mestre publica o estado oficial da mesa; cada jogador publica só o
  próprio personagem e as próprias ações — quem recebe confere o dono
  antes de aplicar (mover, atacar, editar). Lista de quem está na sala
  em **📜 Mesa**. Sem internet, a demonstração funciona local e salva.
- **PDF de história/livro** para consultar na mesa (fica no aparelho).
- **Registro da mesa** com rolagens, ataques, magias, movimentos e turnos.

## Limites honestos
- Sala usa broker MQTT público gratuito: ótimo para jogar, sem garantia de
  SLA. As permissões são **de mesa/confiança**: o app impede jogador de
  controlar personagem alheio, mas quem tem o código entra na sala — use
  código difícil de adivinhar (não é segurança criptográfica).
- Alcance é estimado pela posição dos tokens no mapa (mesa ≈ 18×12 m).
- PDF não sincroniza entre aparelhos.
- APK assinado com chave debug (teste); Play Store depois.
- Mapas desenhados por código; névoa de guerra e dados 3D ficam para depois.

## Referências pesquisadas (ideias, sem copiar código/arte)
| Ferramenta | O que faz bem | O que pegamos de ideia |
|---|---|---|
| Roll20 | Mesa completa no navegador | Ficha + dados + mapa, permissões por dono |
| Foundry VTT | Customização e iluminação | Cenas configuráveis, luz de tocha/lareira |
| Owlbear Rodeo | Entrar sem conta, em minutos | Sala por código, simplicidade |
| Alchemy RPG | Cena cinematográfica | Ambientação primeiro, banner no projetor |
| Tabletop Simulator | Objetos e dados animados | Dado gigante e efeitos de ataque |
| D&D Beyond | Ficha D&D que calcula | Ficha, CA, dano e slots automáticos |
| Syrinscape | Paisagem sonora | Sons de dado, espada e crítico gerados |
