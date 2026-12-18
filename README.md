# Mesa Viva — RPG de mesa e ambientação (MVP)

App web + APK Android (projetor) para jogar RPG de mesa com ambientação.

## Como usar
1. Abra `index.html` (ou o link publicado) e crie uma sala (código de 5 letras).
2. **Projetor**: no projetor Android/TV, instale `MesaViva.apk` (abre direto em modo projetor, tela cheia, paisagem) ou abra a página e toque em Projetor. Digite o mesmo código de sala.
3. **Mestre**: no seu celular/PC, entre como Mestre com o mesmo código — controla cena, personagens, dados e efeitos.
4. **Jogadores**: entram como Jogador com o mesmo código, rolam dados e movem tokens.

Tempo real entre aparelhos via MQTT público (custo zero, sem conta). Sem internet, funciona local no aparelho (estado salvo no navegador).

## MVP (pronto)
- Mapa com grade configurável e 8 cenas de ambientação (taverna, floresta, masmorra, castelo, caverna, vulcão, neve, navio)
- Tokens de personagens arrastáveis com animação de caminhada, HP visível
- Dados d4, d6, d8, d10, d12, d20, d100 + quantidade, modificador e vantagem, com animação, som, crítico/falha crítica e banner no projetor
- Cadastro D&D: nome, classe (12 + NPC/monstro), raça, ícone, cor, HP, CA, nível, atributos, arma (dano rola automático ao atacar)
- Efeitos animados: ataque/espada, fogo, magia, cura, chuva
- Som ambiente gerado (sem arquivo), ligado/desligado
- PDF de história/livros: subir e consultar dentro da mesa
- Registro da mesa (rolagens e movimentos)
- APK Android do projetor (WebView fullscreen, tela sempre acesa)

## Depois (próximas versões)
- Mapas com imagem própria (upload de mapa) e névoa de guerra
- Iniciativa/turnos automáticos e condições (envenenado, caído…)
- Ficha completa D&D (perícias, magias, inventário) e outros sistemas
- Dados 3D físicos de verdade (WebGL) e skins de dados
- Trilhas sonoras por cena e efeitos de clima contínuos
- Contas/salas persistentes e histórico de campanha na nuvem
- Publicação permanente (GitHub Pages) e Play Store

## Limites honestos do MVP
- Sala em tempo real usa broker MQTT público gratuito: ótimo para jogar, sem garantia de SLA; qualquer pessoa com o código entra (use código difícil de adivinhar).
- PDF fica só no aparelho de quem subiu (não sincroniza).
- APK assinado com chave debug (teste); release/Play Store depois.
- Não testado em aparelho físico/projetor real ainda.

## Referências pesquisadas (ideias, sem copiar código/arte)
| Ferramenta | O que faz bem | O que pegamos de ideia |
|---|---|---|
| Roll20 | Mesa completa no navegador, fichas de muitos sistemas, marketplace | Ficha + dados + mapa num lugar só; macros rápidas |
| Foundry VTT | Customização total, módulos, iluminação dinâmica | Configurável pelo mestre; cenas/layouts ajustáveis |
| Owlbear Rodeo | Mapa e tokens em minutos, jogador entra sem conta | Entrar por código de sala, sem cadastro; simplicidade |
| Alchemy RPG | Cenas cinematográficas, áudio e apresentação | Ambientação primeiro: cena, banner e handout no projetor |
| Tabletop Simulator | Mesa física 3D, objetos e dados realistas | Animação de dados e efeitos visuais na tela |
| D&D Beyond | Ficha D&D que calcula tudo, dados digitais | Cadastro D&D (classe/raça/HP/CA/atributos/arma) |
| Syrinscape | Paisagens sonoras imersivas por cena | Som ambiente + soundboard (porta, rugido, ouro, trovão) |

Incorporado nesta versão: iniciativa/turnos, condições nos personagens, névoa de guerra simples, ping no mapa, handout/recado na tela do projetor, macros (ataque/perícia/resistência) e soundboard.
