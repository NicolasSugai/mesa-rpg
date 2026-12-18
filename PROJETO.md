# Mesa Viva — especificação do projeto e prompt para o StitchAI

> Documento de produto e design. A ideia central é simples: **o projetor é a mesa; o celular é o controle**. O mestre controla a história, o cenário, os monstros e os NPCs. Cada jogador controla somente o próprio personagem, sua ficha, sua história e suas ações.

---

## 1. Visão do produto

O **Mesa Viva** é um sistema de ambientação e controle para RPG de mesa presencial, inicialmente focado em **Dungeons & Dragons**.

Ele não tenta substituir a conversa, a interpretação ou os dados físicos. Ele resolve o que costuma atrasar a sessão:

- mostrar o mapa e os personagens para todo mundo no projetor;
- manter fichas, PV, CA, magias, ataques e condições organizados;
- rolar dados com animação quando o grupo quiser;
- aplicar dano, cura, condições e consumo de recursos sem conta manual;
- guardar o histórico de cada campanha/história;
- permitir que cada pessoa controle apenas o que é seu;
- continuar a mesma mesa em outra sessão sem reconstruir tudo.

### Frase-guia

**Projetor mostra. Celular controla. A mesa continua sendo de mesa.**

### Princípios

1. **Tela limpa primeiro.** Poucos botões visíveis; detalhes aparecem quando necessários.
2. **Um papel, um controle.** Mestre e jogador não veem a mesma interface poluída.
3. **Personagem é do jogador.** Outro jogador não move, edita ou usa recursos dele.
4. **Mesa é persistente.** Campanha, personagens, criaturas, cenas e histórico ficam salvos.
5. **Automação sem esconder a regra.** O app mostra a conta: dado + modificador + proficiência = total.
6. **Presencial antes de online.** Funciona na sala, com projetor e celulares; conexão remota é bônus.
7. **Configurável sem virar painel de avião.** Resolução, escala, grade e cores são ajustes simples.
8. **Sem cara de IA.** Visual profissional, consistente, com poucos efeitos e nenhuma decoração gratuita.

---

## 2. Conceito de uso

### 2.1 Projetor: a tela da mesa

O projetor roda em Android, TV, computador ou navegador em tela cheia. Ele **não é uma tela de cadastro** e quase não recebe comandos diretos.

Mostra apenas o que ajuda o grupo:

- mapa/cena atual;
- personagens, monstros e NPCs visíveis;
- nomes, cores e barras de PV quando o mestre permitir;
- ordem de iniciativa e destaque de quem está no turno;
- rolagem de dados grande e legível;
- animações de movimento, ataque, magia, cura e dano;
- imagem, carta, mapa ou handout revelado pelo mestre;
- código da mesa de forma discreta quando alguém precisa entrar.

O projetor não mostra senhas, fichas completas, anotações privadas, monstros ocultos nem controles administrativos.

### 2.2 Celular do mestre: controle da história

O mestre usa o celular como controle remoto da sessão. Ele controla:

- a mesa/campanha e suas configurações;
- cenas, mapas, iluminação, névoa e handouts;
- monstros, NPCs e personagens criados por ele;
- biblioteca e histórico de criaturas daquela história;
- iniciativa, rodadas, turnos e condições;
- dados públicos ou secretos;
- o que aparece ou fica oculto no projetor;
- permissões dos jogadores;
- pausa, descanso, fim de sessão e resumo.

### 2.3 Celular do jogador: controle do próprio personagem

O jogador controla somente:

- seu personagem e sua posição, quando permitido pelo turno/regra da mesa;
- ficha, atributos, perícias e testes;
- ataques, magias, habilidades e itens;
- PV, recursos, condições e anotações pessoais;
- história, personalidade, objetivos e inventário;
- cor e aparência do token;
- rolagens públicas ou privadas para o mestre, conforme a mesa permitir.

Ele pode **ver** informações públicas dos outros, mas não editar nem controlar personagens alheios.

### 2.4 Desktop/tablet

Desktop e tablet são versões ampliadas do controle, úteis para preparar a mesa, cadastrar criaturas, importar PDF e organizar cenas. Durante a sessão, a prioridade continua sendo celular + projetor.

---

## 3. Login e ID do jogador

A entrada deve ser extremamente simples.

### Tela de login

A tela inicial contém somente:

- nome do jogador;
- senha;
- botão **Entrar**;
- ação secundária discreta: **Primeira vez? Criar meu ID**.

Não pedir e-mail, telefone, CPF, data de nascimento ou rede social no fluxo principal.

### ID do jogador

Ao criar a conta, o sistema gera um ID curto e permanente, por exemplo:

`MV-7K4P-92`

Esse ID:

- identifica o jogador entre mesas;
- guarda personagens, mesas, preferências e progresso;
- pode ser copiado/compartilhado para o mestre convidar a pessoa;
- aparece no perfil e, discretamente, na lista de participantes;
- não substitui a senha e não deve funcionar sozinho como credencial.

### Depois do login

Ao entrar, a primeira tela é **Minhas mesas**, com:

- continuar a última mesa;
- mesas em que a pessoa é mestre;
- mesas em que participa como jogador;
- entrar em uma mesa por código;
- criar uma nova mesa;
- perfil/ID e configurações básicas.

### Segurança mínima do produto

Mesmo sendo simples para o usuário, senha nunca deve ser salva em texto puro. O sistema deve usar autenticação adequada, sessão segura e recuperação de acesso definida antes de uso público. Para protótipo local, deixar claro quando os dados estão apenas no aparelho.

---

## 4. “Mesa” significa jogo/história

Uma **mesa** é uma campanha ou história persistente. Não é apenas uma sala temporária.

Exemplos:

- “A Mina Perdida”;
- “Crônicas de Valdoria”;
- “One-shot da Taverna”;
- “Campanha dos Dragões”.

Cada mesa guarda:

- nome, capa, descrição e sistema de regras;
- mestre responsável;
- código de convite;
- jogadores participantes e seus personagens;
- cenas e mapas;
- criaturas e NPCs já usados;
- itens, magias e habilidades cadastrados para aquela história;
- sessões anteriores e registro de acontecimentos;
- PDFs, imagens, handouts e anotações do mestre;
- regras da casa;
- estado atual: cena, iniciativa, rodada, PV e condições.

### Histórico da mesa

Tudo que foi usado na história fica reaproveitável:

- monstro derrotado pode voltar em outro encontro;
- NPC conhecido continua com nome, imagem e anotações;
- criatura criada pelo mestre fica na biblioteca da mesa;
- personagem antigo pode ser arquivado sem apagar a ficha;
- cena anterior pode ser reaberta;
- registro mostra quando algo foi usado e em qual sessão.

Estados sugeridos para criaturas/NPCs:

- **Na cena**;
- **Preparado**;
- **Oculto**;
- **Derrotado**;
- **Arquivado**;
- **Histórico**.

### Entrar em uma mesa

Fluxo do jogador:

1. Faz login.
2. Toca em **Entrar com código**.
3. Digita o código da mesa.
4. Escolhe um personagem existente ou cria um novo.
5. Aguarda aprovação do mestre, se a mesa exigir.
6. Entra direto no controle do próprio personagem.

Fluxo do mestre:

1. Faz login.
2. Cria ou abre uma mesa.
3. Escolhe a cena inicial.
4. Compartilha o código.
5. Conecta o projetor.
6. Inicia ou retoma a sessão.

---

## 5. Papéis e permissões

| Ação | Mestre | Jogador | Projetor |
|---|---:|---:|---:|
| Criar/editar mesa | Sim | Não | Não |
| Trocar cena/mapa | Sim | Não | Não |
| Criar monstros/NPCs | Sim | Não | Não |
| Controlar monstros/NPCs | Sim | Não | Não |
| Criar próprio personagem | Sim | Sim | Não |
| Editar personagem de outro jogador | Sim, com registro | Não | Não |
| Mover próprio personagem | Sim | Sim | Não |
| Mover personagem alheio | Sim | Não | Não |
| Usar ataque/magia própria | Sim | Sim | Não |
| Ver ficha completa alheia | Sim | Somente dados públicos | Não |
| Revelar handout | Sim | Não | Mostra |
| Rolar dado secreto | Sim | Para o mestre, se permitido | Não mostra |
| Encerrar sessão | Sim | Não | Não |

Toda alteração importante deve entrar no registro da mesa: quem fez, o quê, quando e qual foi o resultado.

---

## 6. Cor personalizável do personagem

Cada jogador escolhe a cor principal do personagem. Isso é essencial quando há dois personagens da mesma classe e raça.

A cor aparece em:

- anel do token no mapa;
- nome sobre o token;
- destaque do turno;
- dados rolados pelo jogador;
- botões principais da tela do personagem;
- linha do personagem na iniciativa;
- efeitos simples de ação, sem mudar a cor natural de fogo, gelo etc.

Além da cor, permitir um símbolo ou padrão simples — círculo, losango, estrela, folha, espada, lua — para não depender só de cor. O app deve avisar se outro personagem da mesa já usa cor muito parecida, mas não bloquear a escolha.

---

## 7. Estudo de D&D aplicado ao produto

O foco inicial é D&D. O app deve entender a lógica da ficha, não apenas guardar texto.

### 7.1 Regra central

A maioria dos testes usa:

**1d20 + modificador do atributo + bônus de proficiência, se aplicável**

O resultado é comparado a uma **CD** (Classe de Dificuldade) ou à **CA** (Classe de Armadura) do alvo.

O app deve mostrar a conta de forma transparente, por exemplo:

`d20 14 + DES 3 + proficiência 2 = 19`

Também deve suportar:

- vantagem: rola dois d20 e usa o maior;
- desvantagem: rola dois d20 e usa o menor;
- bônus e penalidades temporárias;
- crítico natural 20;
- falha natural 1, conforme regra da mesa;
- rolagem pública, privada ou somente para o mestre.

### 7.2 Atributos

Seis atributos:

- **FOR** — Força;
- **DES** — Destreza;
- **CON** — Constituição;
- **INT** — Inteligência;
- **SAB** — Sabedoria;
- **CAR** — Carisma.

Modificador calculado automaticamente:

`modificador = floor((valor do atributo - 10) / 2)`

Exemplos: 8–9 = −1; 10–11 = 0; 12–13 = +1; 16–17 = +3; 20 = +5.

### 7.3 Proficiência

O bônus de proficiência cresce com o nível do personagem. Ele pode se aplicar a:

- testes de resistência;
- perícias;
- ataques com armas;
- ferramentas;
- CD de magias e habilidades;
- outros recursos da classe.

A ficha deve indicar claramente onde há proficiência e onde há especialização/perícia dobrada, quando existir.

### 7.4 Perícias

Perícias e atributo-base:

- **FOR:** Atletismo.
- **DES:** Acrobacia, Furtividade, Prestidigitação.
- **INT:** Arcanismo, História, Investigação, Natureza, Religião.
- **SAB:** Intuição, Lidar com Animais, Medicina, Percepção, Sobrevivência.
- **CAR:** Atuação, Enganação, Intimidação, Persuasão.

Cada perícia mostra:

- total calculado;
- atributo-base;
- proficiência ou especialização;
- botão para rolar;
- valor passivo quando relevante, principalmente Percepção passiva.

### 7.5 Testes de resistência

Um para cada atributo. A ficha guarda proficiências e bônus temporários. Ao tocar, o app rola e mostra a conta.

### 7.6 Combate

Campos principais:

- **CA** — Classe de Armadura;
- **PV atuais, PV máximos e PV temporários**;
- **iniciativa** — normalmente d20 + modificador de DES;
- **deslocamento**;
- **bônus de proficiência**;
- **dados de vida**;
- **testes contra a morte**;
- **condições**;
- **resistências, vulnerabilidades e imunidades**;
- **sentidos** e percepção passiva;
- **idiomas**.

Economia de ações no turno:

- movimento;
- ação;
- ação bônus;
- reação;
- interação simples com objeto;
- ação livre/fala curta, conforme o mestre.

A interface do jogador deve mostrar essas opções sem transformar a tela em uma planilha. Durante o turno, destacar: **Mover**, **Atacar**, **Magia**, **Habilidade**, **Item** e **Encerrar turno**.

### 7.7 Ataques

Cada ataque cadastrado pode ter:

- nome;
- arma ou origem;
- atributo usado;
- bônus total de ataque;
- alcance;
- dado e tipo de dano;
- dano adicional;
- crítico;
- propriedades: acuidade, leve, pesada, arremesso, munição etc.;
- munição atual;
- descrição curta;
- efeito visual e som;
- usos por descanso, se houver.

Fluxo:

1. Jogador escolhe o ataque.
2. Escolhe o alvo no mapa ou na lista.
3. App confere alcance, se a mesa usa grade.
4. Rola d20 + bônus contra a CA.
5. Mostra acerto, erro ou crítico.
6. Rola dano e aplica resistências/vulnerabilidades.
7. Desconta PV e registra no histórico.
8. Projetor anima o ataque e o resultado.

O mestre pode corrigir manualmente qualquer resultado.

### 7.8 Magias e espaços de magia

Cada magia cadastrada pode ter:

- nome;
- nível: truque ou 1º ao 9º nível;
- escola;
- tempo de conjuração;
- alcance;
- componentes verbal, somático e material;
- duração;
- concentração;
- ritual;
- alvo/área;
- teste de resistência exigido;
- dado de dano ou cura;
- efeito em níveis superiores;
- descrição;
- efeito visual.

A ficha guarda:

- atributo de conjuração;
- CD para resistir às magias;
- bônus de ataque mágico;
- magias conhecidas/preparadas;
- espaços de magia por nível: total e restantes;
- concentração atual;
- recursos especiais da classe.

Ao conjurar, o app consome o espaço escolhido, pede alvo quando necessário, rola ataque ou resistência, aplica dano/cura/condição e mostra o efeito no projetor.

### 7.9 Habilidades e recursos

Habilidades de classe, raça/espécie, antecedente e talentos podem ter:

- nome e origem;
- descrição;
- ação, ação bônus, reação ou passiva;
- usos atuais e máximos;
- recarga em descanso curto ou longo;
- dado associado;
- CD ou bônus;
- efeito visual;
- condição aplicada.

Exemplos de recursos: fúria, inspiração, ki/pontos de foco, canalizar divindade, forma selvagem, surto de ação, ataque furtivo e similares. O cadastro deve ser flexível para não depender de uma lista fechada.

### 7.10 Condições

Condições comuns que o app deve reconhecer:

- agarrado;
- amedrontado;
- atordoado;
- caído;
- cego;
- enfeitiçado;
- envenenado;
- exaustão;
- incapacitado;
- inconsciente;
- invisível;
- paralisado;
- petrificado;
- restringido;
- surdo.

Cada condição mostra ícone, descrição curta, duração/rodadas restantes e origem. No projetor, aparece como selo pequeno no token, sem poluir o mapa.

### 7.11 Descanso

**Descanso curto:**

- gastar dados de vida para recuperar PV;
- recuperar recursos que recarregam no descanso curto;
- registrar tempo passado.

**Descanso longo:**

- recuperar PV conforme regra adotada;
- recuperar espaços de magia e recursos;
- recuperar parte dos dados de vida;
- encerrar efeitos temporários;
- registrar novo dia/sessão, se o mestre quiser.

### 7.12 Ficha completa do personagem

Seções:

1. **Resumo:** retrato, nome, jogador, classe, nível, raça/espécie, antecedente, cor, PV, CA, iniciativa, deslocamento.
2. **Atributos e perícias:** seis atributos, resistências, perícias e passivas.
3. **Combate:** ataques, dano, condições, recursos e testes contra a morte.
4. **Magias:** truques, preparadas/conhecidas, espaços e concentração.
5. **Habilidades:** classe, espécie, talentos e recursos.
6. **Inventário:** armas, armadura, itens, poções, moedas e peso opcional.
7. **História:** personalidade, ideais, vínculos, defeitos, objetivos, aliados, segredos e anotações.
8. **Registro:** rolagens, dano, cura, itens usados e eventos importantes.

### 7.13 Criaturas e NPCs do mestre

Ficha de criatura/NPC:

- nome e imagem/token;
- tipo, tamanho e alinhamento opcional;
- nível de desafio/XP opcional;
- CA, PV, deslocamento;
- atributos e modificadores;
- resistências de teste e perícias;
- sentidos e idiomas;
- resistências, vulnerabilidades e imunidades;
- traços especiais;
- ações, ações bônus, reações e ações lendárias;
- magias, se houver;
- comportamento e anotações privadas do mestre;
- quantidade de cópias no encontro;
- estado: oculto, ativo, derrotado, arquivado.

O mestre pode duplicar uma criatura da biblioteca da mesa e numerá-la automaticamente: Goblin 1, Goblin 2, Goblin 3.

### 7.14 Conteúdo e direitos

O app deve permitir cadastro manual e importação de conteúdo do próprio grupo. Não embutir livros completos ou textos protegidos sem licença. PDFs enviados pelo usuário ficam associados à mesa, com acesso controlado pelo mestre.

---

## 8. Telas do aplicativo

### 8.1 Login

Objetivo: entrar em segundos.

Elementos:

- marca Mesa Viva;
- nome;
- senha;
- botão Entrar;
- criar ID;
- mensagem simples de erro;
- fundo de fantasia discreto, sem ilustração chamativa.

### 8.2 Minhas mesas

Elementos:

- saudação e ID do jogador;
- continuar última mesa;
- lista de mesas com capa, nome, papel, última sessão e personagens;
- botões **Entrar com código** e **Nova mesa**;
- busca simples quando houver muitas mesas.

### 8.3 Criar ou entrar em mesa

Criar:

- nome da história;
- sistema: D&D;
- capa/cor;
- descrição curta;
- código gerado;
- exigir aprovação de jogadores: sim/não.

Entrar:

- código;
- mesa encontrada;
- escolher personagem ou criar;
- aguardar aprovação, quando necessário.

### 8.4 Visão da mesa — mestre

Tela inicial do controle do mestre, limpa e operacional:

- nome da mesa e código;
- cena atual em miniatura;
- status do projetor e jogadores conectados;
- ações principais: **Cena**, **Criaturas**, **Iniciativa**, **Dados**, **Projetor**;
- participantes e personagens;
- sessão atual e botão encerrar.

### 8.5 Visão da mesa — jogador

- personagem em destaque com retrato e cor;
- PV, CA e condições;
- cena atual resumida;
- turno atual;
- ações principais: **Mover**, **Atacar**, **Magia**, **Ficha**, **Dados**;
- outros participantes somente em leitura.

### 8.6 Controle de cena do mestre

- escolher mapa/cena;
- grade ligada/desligada e tamanho;
- iluminação/ambiente;
- névoa e áreas reveladas;
- handout para projetor;
- música/sons ambientes;
- resolução/formato do projetor;
- prévia do que o projetor mostra.

### 8.7 Biblioteca da mesa

Abas:

- Criaturas;
- NPCs;
- Personagens;
- Cenas;
- Itens;
- Histórico.

Busca, filtros simples, duplicar, arquivar e adicionar à cena. Mostrar claramente o que já foi usado naquela história.

### 8.8 Combate e iniciativa — mestre

- lista ordenada por iniciativa;
- PV e condições resumidos;
- rodada e turno atual;
- próximo turno;
- adicionar/remover participante;
- aplicar dano/cura/condição;
- ocultar ou revelar criatura;
- encerrar combate.

### 8.9 Personagem — ações do jogador

Tela principal durante o jogo:

- retrato, nome, classe/nível e cor;
- PV grande, CA, deslocamento e condições;
- turno e ações restantes;
- botões grandes: Mover, Atacar, Magia, Habilidade, Item, Dados;
- lista curta de ataques/magias favoritas;
- encerrar turno quando for sua vez.

### 8.10 Ficha do personagem

Navegação por abas ou seções:

- Resumo;
- Atributos;
- Magias;
- Habilidades;
- Inventário;
- História.

Editar deve ser possível sem sair da mesa, mas campos calculados ficam bloqueados ou identificados como automáticos.

### 8.11 Criar/editar personagem

Fluxo em etapas curtas:

1. Nome, retrato, cor e símbolo.
2. Raça/espécie, classe, nível e antecedente.
3. Atributos.
4. PV, CA, deslocamento e proficiências.
5. Ataques e equipamentos iniciais.
6. Magias/habilidades.
7. História e anotações.

Permitir salvar incompleto e continuar depois.

### 8.12 Dados

- d4, d6, d8, d10, d12, d20 e d100;
- quantidade e modificador;
- vantagem/desvantagem;
- motivo da rolagem;
- pública, privada ou para o mestre;
- resultado grande, conta visível e animação no projetor;
- histórico recente.

### 8.13 Projetor

- mapa em tela cheia;
- tokens com cor, nome e PV opcional;
- iniciativa discreta na lateral ou topo;
- banner de turno;
- dado e efeitos no centro;
- handout em tela cheia quando revelado;
- código da mesa pequeno no canto;
- nenhum menu administrativo.

### 8.14 Configurações de tela

- formato: preencher, 16:9, 4:3, 21:9;
- resolução/qualidade;
- escala da interface;
- tamanho dos tokens;
- grade e tamanho da grade;
- mostrar nomes/PV;
- tela cheia;
- testar projetor.

---

## 9. Mobile vertical e horizontal

### Vertical

Uso principal do jogador e do mestre em pé ou sentado à mesa.

- Uma coluna.
- Cabeçalho curto.
- Conteúdo rolável.
- Barra inferior com no máximo quatro destinos.
- Ação principal fixa e fácil de alcançar com o polegar.
- Cartões grandes, pouco texto por tela.
- Formulários em etapas, não uma ficha inteira de uma vez.

Barra sugerida do jogador:

**Personagem | Ações | Ficha | Mesa**

Barra sugerida do mestre:

**Mesa | Cena | Criaturas | Combate**

Dados podem ser botão flutuante discreto ou ação dentro de Ações/Combate.

### Horizontal

Uso para mapa de controle, combate e ficha resumida.

- Mapa ou lista principal à esquerda.
- Painel contextual à direita.
- Ações em coluna estreita.
- Sem reduzir fonte a ponto de ficar ilegível.
- Tokens e botões com alvo de toque confortável.
- Projetor sempre horizontal/tela cheia.

### Regras de usabilidade

- Alvos de toque de pelo menos 44–48 px.
- Nada importante escondido atrás de gesto secreto.
- Confirmar apenas ações destrutivas ou irreversíveis.
- Desfazer dano, cura, movimento e rolagem quando possível.
- Estados vazios explicam o próximo passo em uma frase.
- Ícones sempre acompanhados de texto nas ações principais.
- Não usar emoji como ícone principal da interface final.

---

## 10. Direção visual

### Personalidade

Fantasia profissional e contemporânea: mesa de madeira, pergaminho, couro, latão e pedra, mas com interface limpa de aplicativo moderno. Nada de excesso de brilho, gradiente roxo, neon ou “cara de IA”.

### Paleta sugerida

- Fundo escuro: carvão quente `#171512`;
- Superfície: `#221F1A`;
- Pergaminho claro: `#F3EAD8`;
- Texto principal em fundo escuro: `#F5EFE3`;
- Texto secundário: `#B8AE9D`;
- Latão/dourado discreto: `#C49A4A`;
- Verde profundo de apoio: `#315C4D`;
- Vermelho de perigo: `#B84A3A`;
- Azul de informação/magia: `#4C6F91`.

A cor do personagem é um acento pessoal e não deve dominar toda a interface.

### Tipografia

- Títulos com serifada elegante e legível, usada com moderação.
- Interface e números com sans-serif limpa.
- Números de PV, CA e dados grandes e tabulares.
- Nada de fonte medieval difícil de ler em formulários.

### Componentes

- Cartões com borda fina e sombra mínima.
- Cantos moderadamente arredondados.
- Botões sólidos para ação principal; contorno para secundária.
- Selos pequenos para condição, turno e estado.
- Barras de PV simples.
- Token circular com retrato, anel colorido e símbolo.
- Ícones lineares consistentes.

### Movimento

- Transições curtas e úteis.
- Dado rola e para com resultado claro.
- Token desliza até a nova posição.
- Ataque mostra trajetória/efeito breve.
- Dano e cura sobem como número flutuante.
- Respeitar redução de movimento do sistema.

---

## 11. Modelo de dados essencial

### Usuário

- `id` interno;
- `public_id` — ID do jogador;
- nome;
- credencial segura;
- avatar/cor preferida;
- mesas participadas;
- preferências de tela e acessibilidade.

### Mesa

- `id`;
- nome, capa e descrição;
- sistema de regras;
- mestre;
- código de convite;
- participantes e papéis;
- cena atual;
- sessão atual;
- regras da casa;
- biblioteca de criaturas/NPCs/cenas/itens;
- arquivos e handouts;
- histórico.

### Personagem

- `id`;
- mesa;
- jogador dono;
- nome, retrato, cor e símbolo;
- raça/espécie, classe, subclasse, nível, antecedente;
- atributos, proficiências e perícias;
- PV, CA, iniciativa, deslocamento;
- ataques, magias, habilidades e recursos;
- inventário e moedas;
- condições e concentração;
- história e anotações;
- posição no mapa;
- estado: ativo, arquivado, morto, aposentado.

### Criatura/NPC

- `id`;
- mesa de origem;
- modelo base e cópias;
- ficha de combate;
- ações e traços;
- imagem/token e cor;
- visibilidade;
- estado e histórico de uso;
- anotações privadas do mestre.

### Cena

- mapa/imagem;
- grade e escala;
- iluminação e ambiente;
- tokens e posições;
- áreas ocultas/reveladas;
- handouts;
- sons ambientes;
- notas do mestre.

### Sessão e registro

- data, início e fim;
- participantes presentes;
- cena inicial/final;
- rolagens e ações;
- dano, cura, condições e recursos gastos;
- criaturas usadas;
- resumo editável pelo mestre.

---

## 12. Fluxos principais

### Preparar uma sessão

1. Mestre abre a mesa.
2. Escolhe ou cria a cena.
3. Adiciona criaturas da biblioteca da história.
4. Deixa monstros ocultos.
5. Conecta o projetor.
6. Compartilha o código.
7. Jogadores entram e assumem seus personagens.
8. Mestre inicia a sessão.

### Combate

1. Mestre inicia iniciativa.
2. App rola ou recebe valores manuais.
3. Projetor mostra ordem e turno.
4. Jogador da vez usa o celular para mover/atacar/conjurar.
5. Resultado aparece no projetor.
6. Mestre controla monstros e avança turnos.
7. Ao terminar, condições e recursos ficam registrados.

### Encerrar sessão

1. Mestre encerra ou pausa.
2. App salva PV, recursos, posições, cena e histórico.
3. Gera resumo simples.
4. Próxima sessão retoma do mesmo ponto.

---

## 13. MVP e evolução

### MVP

- Login simples com ID de jogador.
- Criar/entrar em mesa por código.
- Papéis mestre/jogador/projetor.
- Personagem com cor, ficha D&D essencial e ações cadastráveis.
- Biblioteca da mesa com criaturas/NPCs e histórico.
- Cena/mapa no projetor.
- Tokens e movimento.
- Dados animados.
- Iniciativa, PV, dano, cura e condições.
- Ataques e magias com dano automático.
- Mobile vertical/horizontal e projetor configurável.

### Depois

- Mapas enviados pelo mestre e editor de cena.
- Névoa de guerra avançada e iluminação dinâmica.
- Loja/biblioteca de conteúdo licenciado.
- Outros sistemas além de D&D.
- Voz/vídeo para jogo remoto.
- Automação avançada de talentos e subclasses.
- Exportação de ficha e resumo da campanha.

---

## 14. Prompt pronto para colar no StitchAI

Copie o bloco abaixo. Ele foi escrito para gerar um conjunto consistente de telas, não apenas uma imagem isolada.

```text
Crie o design completo de um aplicativo chamado “Mesa Viva”, para RPG de mesa presencial, inicialmente focado em Dungeons & Dragons.

CONCEITO CENTRAL
O projetor é a tela da mesa. O celular é apenas o controle.
- O projetor mostra mapa, personagens, monstros, iniciativa, dados animados, ataques, magias e handouts para todo o grupo.
- O celular do mestre controla a mesa/história, cenas, mapas, monstros, NPCs, iniciativa, turnos e o que aparece no projetor.
- O celular de cada jogador controla somente o próprio personagem: ficha, história, movimento, ataques, magias, habilidades, itens e dados.
- Um jogador nunca controla ou edita o personagem de outro jogador.
- “Mesa” significa uma campanha/história persistente. Cada mesa guarda jogadores, personagens, cenas, criaturas e NPCs já usados, sessões anteriores, arquivos e histórico. Criaturas usadas naquela história ficam na biblioteca da mesa para reutilização.

ESTILO VISUAL
Fantasia profissional, minimalista e contemporânea. Interface limpa, séria e intuitiva, sem cara de IA, sem neon, sem gradientes chamativos, sem excesso de ornamentos e sem emojis como ícones.
Use fundo carvão quente #171512, superfícies #221F1A, pergaminho #F3EAD8, texto claro #F5EFE3, texto secundário #B8AE9D, latão discreto #C49A4A, verde profundo #315C4D, vermelho sóbrio #B84A3A e azul de magia #4C6F91.
Títulos com serifada elegante e legível; interface, formulários e números com sans-serif limpa. Números importantes grandes. Cartões com borda fina, sombra mínima e cantos moderadamente arredondados. Ícones lineares consistentes, sempre com rótulo nas ações principais. Muito espaço em branco/espaço vazio, hierarquia clara e poucos elementos por tela.

REGRAS DE UX
- Mobile vertical e horizontal.
- Controles simples, botões grandes e alvos de toque de pelo menos 48px.
- No máximo quatro destinos na navegação inferior.
- Não colocar ficha inteira, mapa, inventário e todas as ações na mesma tela.
- Mostrar primeiro o essencial; detalhes em abas, folhas inferiores ou telas próprias.
- Toda rolagem mostra a conta: d20 + modificador + proficiência = total.
- Campos calculados devem parecer automáticos e não editáveis.
- A cor escolhida pelo jogador aparece no anel do token, nome, turno, dados e destaques do personagem. Permitir também um símbolo simples para diferenciar personagens da mesma classe/raça e da mesma cor.
- Projetor sem menus administrativos, sem ficha completa e sem anotações privadas.

GERE ESTAS TELAS, TODAS CONSISTENTES ENTRE SI

1. LOGIN MOBILE VERTICAL
Tela extremamente simples. Marca “Mesa Viva”, subtítulo curto “O projetor é a mesa. O celular é o controle.” Apenas dois campos: Nome e Senha. Botão principal “Entrar”. Ação secundária discreta “Primeira vez? Criar meu ID”. Fundo escuro de fantasia muito discreto, sem ilustração chamativa. Explique visualmente que o ID do jogador salva progresso e personagens entre mesas.

2. MINHAS MESAS — MOBILE VERTICAL
Cabeçalho com nome do jogador e ID público, por exemplo MV-7K4P-92. Destaque “Continuar última mesa”. Lista de mesas/campanhas com capa simples, nome da história, papel da pessoa (Mestre ou Jogador), personagem, última sessão e estado. Botões claros “Entrar com código” e “Nova mesa”. Tela limpa, sem estatísticas desnecessárias.

3. CRIAR OU ENTRAR EM UMA MESA
Duas opções simples em abas ou cartões: “Criar mesa” e “Entrar com código”. Criar mesa pede nome da história, sistema D&D, descrição curta, cor/capa e opção de aprovar jogadores. Entrar pede somente código e mostra a mesa encontrada, mestre e botão para escolher ou criar personagem.

4. CONTROLE DO MESTRE — MOBILE VERTICAL
Tela inicial do mestre dentro de uma mesa. Nome da campanha, código de convite, miniatura da cena atual, status do projetor e jogadores conectados. Ações principais grandes: Cena, Criaturas, Iniciativa, Dados e Projetor. Lista curta de participantes com personagem e cor. Navegação inferior: Mesa, Cena, Criaturas, Combate. Nada de painel poluído.

5. CONTROLE DO MESTRE — MOBILE HORIZONTAL
Versão horizontal da tela do mestre. À esquerda, prévia do mapa/cena com tokens. À direita, painel contextual enxuto com cena atual, jogadores, criaturas preparadas e botões Cena, Criaturas, Iniciativa, Dados e Projetor. Mostrar claramente o que está visível ou oculto no projetor.

6. BIBLIOTECA DA MESA — CRIATURAS E NPCS
Biblioteca persistente daquela história. Abas: Criaturas, NPCs, Cenas, Histórico. Busca simples. Cartões com imagem/token, nome, tipo, nível de desafio, CA, PV e estado: Na cena, Preparado, Oculto, Derrotado ou Histórico. Ações: Adicionar à cena, Duplicar e Editar. Deixar claro que monstros e NPCs já usados na campanha ficam salvos aqui.

7. COMBATE E INICIATIVA DO MESTRE
Lista ordenada de iniciativa com retrato/token, nome, cor do personagem, PV, CA, condições e turno atual destacado. Rodada no topo. Botões grandes: Próximo turno, Dano/Cura, Condição e Encerrar combate. Monstros ocultos identificados apenas para o mestre. Interface rápida para usar durante a sessão.

8. CONTROLE DO JOGADOR — MOBILE VERTICAL
Tela principal do jogador. Personagem em destaque com retrato, nome, classe, nível, raça/espécie e cor personalizada. PV atual/máximo bem grande, CA, deslocamento, condições e indicação de turno. Ações principais grandes: Mover, Atacar, Magia, Habilidade, Item e Dados. Lista curta de ações favoritas. Navegação inferior: Personagem, Ações, Ficha, Mesa. O jogador controla somente este personagem.

9. CONTROLE DO JOGADOR — MOBILE HORIZONTAL
Versão horizontal enxuta. À esquerda, mapa resumido com o token do personagem destacado pela sua cor e outros tokens em leitura. À direita, PV, CA, turno e botões Mover, Atacar, Magia, Habilidade, Item, Dados e Encerrar turno. Sem ficha completa aberta.

10. FICHA D&D — RESUMO E ATRIBUTOS
Ficha organizada em seções/abas: Resumo, Atributos, Magias, Habilidades, Inventário e História. No resumo: retrato, nome, jogador, ID, classe, nível, raça/espécie, antecedente, cor e símbolo, PV, PV temporário, CA, iniciativa, deslocamento, proficiência e percepção passiva. Em atributos: FOR, DES, CON, INT, SAB e CAR com valor e modificador calculado; testes de resistência; perícias com total, proficiência e botão de rolagem. Mostrar cálculos automáticos de forma discreta.

11. MAGIAS, ATAQUES E HABILIDADES
Lista limpa de ações cadastradas. Cada item mostra nome, tipo, bônus de ataque ou CD, alcance, dado de dano/cura, usos ou espaços restantes e botão Usar. Separar Ataques, Truques, Magias preparadas e Habilidades. Mostrar espaços de magia por nível, concentração atual e recursos de classe. Permitir cadastrar nova ação com nome, dado como 2d6+3, bônus, alcance, descrição, usos e efeito visual.

12. INVENTÁRIO E HISTÓRIA DO PERSONAGEM
Duas seções simples. Inventário com armas, armadura, poções, itens importantes e moedas. História com personalidade, ideais, vínculos, defeitos, objetivo, aliados e anotações pessoais. Visual de ficha organizada, não de planilha.

13. CRIAR PERSONAGEM E ESCOLHER COR
Fluxo em etapas curtas com progresso: identidade, raça/espécie e classe, atributos, combate, ações e história. Na primeira etapa, nome, retrato/token, seletor de cor bem visível e símbolo do personagem. Mostrar prévia do token no mapa e avisar se outro jogador usa cor parecida. Permitir salvar e continuar depois.

14. DADOS E RESULTADO
Folha inferior ou tela simples com d4, d6, d8, d10, d12, d20 e d100, quantidade, modificador, vantagem/desvantagem, motivo e visibilidade: pública, privada ou para o mestre. Resultado grande com a conta completa, por exemplo “d20 14 + DES 3 + proficiência 2 = 19”. Crítico e falha natural destacados sem exagero. A cor do personagem aparece no dado.

15. PROJETOR 16:9
Tela cheia horizontal para projetor. Mapa de fantasia detalhado ocupando quase tudo, grade sutil, tokens circulares com retrato, anel colorido, nome e barra de PV discreta. Ordem de iniciativa pequena em uma lateral, turno atual destacado, código da mesa pequeno no canto. Nenhum menu, nenhum formulário, nenhuma ficha. Mostrar também uma variação de estado com dado gigante animado e banner “Vez de Lyra”.

16. CONFIGURAÇÕES DE TELA E PROJETOR
Tela simples para formato Preencher, 16:9, 4:3 e 21:9; qualidade/resolução; escala da interface; tamanho dos tokens; grade ligada/desligada e tamanho; mostrar nomes e PV; botão tela cheia e testar projetor. Prévia pequena do resultado. Ajustes salvos por aparelho.

DETALHES DE D&D QUE DEVEM APARECER CORRETAMENTE
- Atributos FOR, DES, CON, INT, SAB, CAR e modificadores automáticos.
- Bônus de proficiência, testes de resistência e perícias.
- CA, PV atuais/máximos/temporários, iniciativa, deslocamento e percepção passiva.
- Ataques com bônus, alcance, dado e tipo de dano.
- Truques, magias preparadas, espaços de magia, CD de magia, bônus de ataque mágico e concentração.
- Habilidades com usos e recarga em descanso curto/longo.
- Condições como caído, envenenado, amedrontado, invisível e inconsciente.
- Descanso curto, descanso longo e dados de vida.
- Criaturas com tipo, tamanho, nível de desafio, CA, PV, ações, traços e estado na história.

ENTREGA ESPERADA
Gere um sistema de design consistente e as telas acima em alta fidelidade, com componentes reutilizáveis: cabeçalho, navegação inferior, cartões de mesa, cartão de personagem, token, barra de PV, selo de condição, lista de iniciativa, botão de ação, campo de formulário, seletor de cor e resultado de dado. Priorize clareza, uso com uma mão, leitura à distância no projetor e sensação de produto profissional pronto para desenvolvimento.
```

---

## 15. Critérios para aprovar o design gerado

Antes de implementar, conferir:

- O login tem só nome e senha?
- Fica óbvio que celular é controle e projetor é a mesa?
- Mestre e jogador têm telas diferentes e simples?
- Jogador só controla o próprio personagem?
- Mesa aparece como campanha/história persistente?
- Criaturas/NPCs usados ficam no histórico da mesa?
- Cor do personagem é fácil de escolher e enxergar?
- Ficha D&D está completa sem virar planilha?
- Vertical e horizontal funcionam sem apertar tudo?
- Projetor é legível de longe e sem menus?
- Visual parece produto profissional, não imagem gerada aleatória?
