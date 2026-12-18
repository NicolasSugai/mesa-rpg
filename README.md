# Mesa Viva — RPG de mesa e ambientação

App web + APK Android (projetor) para jogar RPG de mesa com ambientação de verdade:
mapa desenhado, personagens ilustrados, dados gigantes animados e combate que
desconta o dano sozinho.

## Como jogar (3 passos)
1. **Crie a sala** — um código de 5 letras liga projetor, mestre e jogadores.
   Sem sala, o botão **▶ Jogar agora (demonstração)** entra direto neste aparelho.
2. **Projete o mapa** — no projetor Android instale `MesaViva.apk` (tela cheia,
   paisagem) ou abra a página e toque em **Projetor**, com o mesmo código.
3. **Jogue** — arraste os personagens pelo mapa, role os dados pelo botão
   **🎲 Dados** e ataque com **⚔️ Atacar** (selecione quem ataca, toque no alvo).

## O que funciona
- **6 mapas desenhados em canvas**: taverna (lareira, mesas, barris), masmorra
  (pilares, sarcófago, tochas), floresta (árvores, caminho, riacho), salão do
  castelo (tapete, trono, estandartes), caverna (cristais, lago, fogueira) e
  navio (convés, canhões, leme) — com grade sutil, iluminação e vinheta.
- **18 retratos ilustrados em SVG** (12 classes D&D + goblin, ogro, esqueleto,
  lobo, dragão, NPC), nome e barra de vida em cada token.
- **Arrastar token** com animação de caminhada; tocar seleciona e abre a ficha
  rápida (PV, CA, arma, curar, +/− PV, remover).
- **Dados d4–d100** com quantidade, bônus e vantagem: dado gigante animado no
  centro da tela (e no projetor), som, crítico/falha crítica destacados.
- **Ataque completo**: projétil de magia ou corte de espada, d20 + bônus contra
  a CA do alvo, dano da arma (dobrado no crítico) descontado da vida, número
  flutuante e registro na mesa.
- **Iniciativa**: rola para todos, ordena turnos, destaca quem está na vez no
  mapa, conta rodadas.
- **Personagem D&D**: nome, classe, raça, PV, CA, nível, arma e dano — ou
  monstros prontos (goblin, ogro, esqueleto, lobo, dragão, guarda).
- **Sala por código em tempo real** (MQTT público, custo zero, sem conta):
  projetor só mostra; mestre e jogadores controlam. Sem internet, funciona
  local e salva o estado no aparelho.
- **PDF de história/livro** para consultar na mesa (fica no aparelho).
- **Registro da mesa** com rolagens, ataques, movimentos e turnos.
- Tutorial de 3 passos na primeira abertura.

## Limites honestos
- Sala usa broker MQTT público gratuito: ótimo para jogar, sem garantia de SLA;
  qualquer pessoa com o código entra (use código difícil de adivinhar).
- Estado da sala é "último a gravar vence" — evitem arrastar o mesmo token em
  dois aparelhos ao mesmo tempo.
- PDF não sincroniza entre aparelhos.
- APK assinado com chave debug (teste); Play Store depois.
- Mapas são desenhados por código (sem imagem própria ainda); névoa de guerra,
  ficha completa e dados 3D ficam para as próximas versões.

## Referências pesquisadas (ideias, sem copiar código/arte)
| Ferramenta | O que faz bem | O que pegamos de ideia |
|---|---|---|
| Roll20 | Mesa completa no navegador | Ficha + dados + mapa num lugar só |
| Foundry VTT | Customização e iluminação | Cenas configuráveis, luz de tocha/lareira |
| Owlbear Rodeo | Entrar sem conta, em minutos | Sala por código, simplicidade |
| Alchemy RPG | Cena cinematográfica | Ambientação primeiro, banner no projetor |
| Tabletop Simulator | Objetos e dados animados | Dado gigante e efeitos de ataque |
| D&D Beyond | Ficha D&D que calcula | Cadastro D&D, CA, dano automático |
| Syrinscape | Paisagem sonora | Sons de dado, espada e crítico gerados |
