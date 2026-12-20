# The Boys Hellaverse

Mod de Minecraft **1.20.1 (Forge 47.3.0)** com oito dimensões temáticas baseadas nos pecados capitais mais o Paraíso.

## Dependências (obrigatórias)

O mod só abre com estes mods instalados:

- **Compound V** 2.3.6 ou superior
- **Compound V Tweaks** 5.2.0 ou superior (que por sua vez exige o **GeckoLib** 4.4.9+)

## Dimensões

| # | ID da dimensão | Nome | Terra | Céu | Extras |
|---|---|---|---|---|---|
| 1 | `hellaverse:orgulho` | Anel do Orgulho | preta | vermelho com pentagrama giratório (sem sol/lua) | água vermelha, dia fixo |
| 2 | `hellaverse:ira` | Anel da Ira | vermelha | laranja-avermelhado | vulcões com cratera de lava, fazendas |
| 3 | `hellaverse:ganancia` | Anel da Ganância | preta | verde-azulado | — |
| 4 | `hellaverse:luxuria` | Anel da Luxúria | roxa | roxo-rosado | — |
| 5 | `hellaverse:gula` | Anel da Gula | amarela | amarelo | — |
| 6 | `hellaverse:inveja` | Anel da Inveja | roxa | verde-oliva | água roxa (oceano/pântano) |
| 7 | `hellaverse:preguica` | Preguiça | rosa | rosa | — |
| 8 | `hellaverse:paraiso` | Paraíso | branca | azul, igual ao Overworld | só animais pacíficos |

O relevo é o mesmo do Overworld (montanhas, rios, cavernas, minérios). Um gerador de chunks próprio (`RingChunkGenerator`) troca pedra, terra, grama e areia pelo bloco de terra do anel. A cor da água e do céu vem do bioma de cada dimensão.

## Black Noir

Mob neutro com a skin enviada, disponível no ovo de spawn da aba criativa.

| Atributo | Valor |
|---|---|
| Vida | 130 |
| Efeitos | Resistência III e `compound_v:generic` (permanentes) |
| Dano | 35 por golpe (atributo base 24 + espada de netherite 7 + Afiação 7 = 4) |
| Arma | espada de netherite com Afiação 7 |
| Projéteis | imune (flechas quicam); quem atirou vira alvo |
| Explosões | dano reduzido em 90% |
| Movimento | escala paredes |
| Furtividade | outros mobs o enxergam a 25% da distância e levam 5 s para percebê-lo |
| Portas/janelas | quebra portas, vidros e painéis no caminho do alvo (respeita `mobGriefing`) |
| Comportamento | só ataca quem o atacou primeiro e mobs hostis |

## Homelander V1

> No jogo o Homelander original agora se chama **Homelander V1** (5000 de vida / 1100 de dano). Existe também o **Homelander** (versão nova), com as mesmas habilidades, efeitos e skin, mas **600 de vida e 70 de dano** (ovo `homelander_new`).

Neutro e hostil: ataca **mobs hostis** e revida quem o atacar, inclusive jogadores. Ovo de spawn na aba criativa. Skin própria (128x128).

| Atributo | Valor |
|---|---|
| Vida / dano | 5000 / 1100 |
| Efeitos | Resistência II, `compound_v:laser_eyes_advanced`, `compound_v:creative_flight` (permanentes) |
| Projéteis | imune (balas das armas contam como projéteis) |
| Dano recebido | −40% em tudo (além da Resistência II), exceto `/kill` e vazio |
| Voo | sempre voando (hover) |
| Laser | feixe vermelho dos olhos (20 de dano a cada 5 ticks por 1,5 s, alcance 4 a 48 blocos), com linha de visão |
| Detecção | enxerga mobs hostis a até 64 blocos, mesmo atrás de paredes |
| Blocos/portas | abre portas e quebra blocos no caminho, **somente** enquanto persegue um mob (respeita `mobGriefing`) |

## Kimiko

Neutra e passiva: só revida quem a atacar. Skin própria.

| Atributo | Valor |
|---|---|
| Vida / dano | 55 / 20 |
| Efeitos | Regeneração III (permanente) |
| Portas | abre portas e quebra as que não consegue abrir |

As skins ficam em `textures/entity/<nome>.png` (modelo de jogador, braços clássicos). Para trocar uma, basta substituir o PNG.

## Web Weaver

Neutro e passivo: só revida quem o atacar. Skin própria.

| Atributo | Valor |
|---|---|
| Vida / dano | 30 / 6,5 |
| Movimento | escala paredes |
| Portas | abre portas |
| Teias | atira uma teia no alvo (3 a 14 blocos): Lentidão III por 3 s e uma teia no local, que some em 10 s |

## Adam (boss)
- **HP 650**, dano 60, voa, barra de vida de boss (amarela). Skin própria (braço fino).
- **Laser**: 30 de dano por pulso, atravessa paredes e **destrói qualquer bloco quebrável** no caminho
  (respeita a gamerule `mobGriefing`; blocos inquebráveis como bedrock e barreira não são afetados).
- Hostil: ataca jogadores e quem o atacar. Ovo de geração: `Adam`.

## Soldier Boy (boss)
- **HP 450**, dano 75 por golpe (46 base + 29 do escudo), **imune a projéteis**, Resistência II e -25% de dano
  (menos resistente que o Homelander, que tem -40%). Barra de vida azul.
- **Chest blast** (`compound_v:chest_blast`): o efeito é concedido, e como o Compound V só o executa em jogadores,
  o mob usa uma explosão de peito própria (carrega 2 s e detona perto do alvo).
- **Escudo do Soldier Boy** (`hellaverse:soldier_boy_shield`): sempre dropa ao morrer, 30 de dano corpo a corpo,
  bloqueia como um escudo normal e tem 3000 de durabilidade (netherite = 2031).
- O escudo aparece como sprite 2D (sem modelo 3D de escudo).
- Hostil: ataca jogadores e quem o atacar.

## Lamplighter
- **HP 100**, dano 20, abre portas, efeito `compound_v_tweaks:lamplighter` permanente. Hostil a jogadores, imune a fogo.
- **Bolas de fogo** (como as do Ghast) e **laser de fogo** (6 de dano por pulso + queima, partículas de chama,
  precisa de linha de visão, acende fogo no ponto final; bem mais fraco que o laser do Adam e não quebra blocos).
- Arma: o **Isqueiro do Lamplighter** (`hellaverse:lighter`), que funciona como isqueiro de pederneira.

## Cherri Bomb
- **HP 18**, dano 2,5, muito rápida, **joga TNT aceso** no alvo e **não sofre dano de explosão**. Hostil a jogadores.

## Alastor (boss)
- **HP 500**, dano 25, **imune a projéteis**, barra de vida verde. Hostil a jogadores.
- **Invoca demônios de sombra** (3 por vez, até 8 vivos) e faz brotar **tentáculos pretos com brilho verde**
  em volta do alvo: aviso verde no chão por 1 s, depois 10 de dano e lentidão forte em quem estiver no local.
  Os tentáculos são desenhados com partículas.
- Segura o **Alastor Staff**, que sempre cai quando ele morre.

### Acordo com o Alastor
- Perto de um Alastor (até 16 blocos), use `/alastor deal <item> [quantidade 1-15]` para receber **qualquer item** do jogo,
  no máximo 15 de cada vez (itens que não empilham vêm em várias unidades). Clicar com o botão direito no Alastor mostra a dica.
- O Alastor **para de te atacar** (a menos que você o ataque). Em troca, a partir do primeiro acordo, a cada segundo há chance de:
  - **Teletransporte** para um lugar aleatório (150 a 500 blocos; em dimensões com teto, 30 a 80) — em média a cada 5 min;
  - **Perder uma pilha inteira** de itens do inventário — em média a cada 1 min;
  - **Dano quase fatal** do nada (a vida cai para meio coração, se tinha mais de 1 coração) — em média a cada 10 min.
- O acordo vale para sempre (sobrevive à morte). Jogadores no criativo/espectador não sofrem o preço.
  `/alastor release` (só operadores) desfaz o acordo. As chances ficam no topo de `AlastorPactEvents`.

## Demônio de Sombra
- **HP 5**, dano 6, rápido. Protege o dono (jogador com o cajado ou o Alastor): ataca quem feriu o dono e o alvo do dono,
  segue o dono, não fere o dono nem outros demônios dele e some após 30 s. Não tem ovo de geração.

## Alastor Staff (`hellaverse:alastor_staff`)
- Botão direito: invoca 3 demônios de sombra que protegem você (máx. 9 ao mesmo tempo, recarga de 20 s, 256 usos).

## Frenchie
- **HP 25**, dano corpo a corpo igual ao de um jogador (1), abre portas, neutro: revida quem o atacar e ataca mobs hostis.
- Atira com as armas do mod (sem gastar munição): **RPG** contra alvos com mais vida máxima que ele, **AK-47 ou revólver**
  (aleatório) contra alvos com vida igual ou menor. A arma aparece na mão dele.
- Skin própria (`textures/entity/frenchie.png`).

## Moxxie
- **HP 15**, dano corpo a corpo 0,5 (metade do jogador), abre portas, imune a fogo, neutro/hostil: revida e ataca mobs hostis.
- Atira de **revólver** (até 24 blocos) ou **sniper** (mais longe). Menor que um jogador (78% do tamanho, hitbox menor).
- Skin própria (`textures/entity/moxxie.png`).

## Asmodeus (boss)
- **HP 2500**, dano 75, **5 blocos de altura**, barra de vida azul, hostil a jogadores, imune a fogo, abre portas.
  Aura de partículas de **fogo azul** (`soul_fire_flame`) em volta do corpo. Skin própria (braço fino); o modelo é
  ampliado automaticamente para 5 blocos.
- **Projétil de fogo azul**: 15 de dano + queima por 6 s, invisível (só as partículas), a cada ~1,5 s a distância.
- **Agarrar**: perto do alvo (até 7 blocos), levanta o alvo à sua frente e despeja **de 4 a 7** projéteis de fogo azul
  nele, depois solta (recarga de 15 s).
- **Agachar**: se não há 5 blocos de altura livres onde está (ou à frente), ou se não acha caminho até o alvo, agacha
  (hitbox 0,9 x 1,9) para passar por portas e vãos; levanta quando cabe de novo.

## Vox (boss)
- **HP 550**, dano 30, hostil a jogadores, abre portas, imune a raios. Skin própria (braço fino).
- **Teletransporte**: reaparece perto do alvo quando está longe (ou de surpresa) e às vezes salta para longe ao ser ferido.
- **Raios**: marca o chão com faíscas por ~0,75 s e então cai um raio no alvo e outro em volta (20 de dano cada).
  Os raios são só visuais: não causam incêndio nem convertem mobs.

## Stormfront (boss)
- **HP 350**, dano 25, hostil a jogadores, **voa**, abre portas (inclusive voando), imune a raios, efeito
  `compound_v:stormfront` permanente. Skin própria em alta resolução (128x128).
- **Raios**: três raios por vez (12 de dano cada), um no alvo e dois em volta, com aviso de faíscas.

## Beelzebub (boss)
- **HP 2100**, dano 90, hostil a jogadores, **voa**, abre portas (inclusive voando). Skin própria em alta resolução (128x128).
- **Mais resistente que o Homelander**: recebe só 50% do dano (o Homelander, 60%) e ainda tem Resistência III
  (o Homelander, II). Imune a empurrão.
- **Fúria** ao chegar em 50% da vida: dano ×1,5 (135), +30% de velocidade, Força II, barra de vida vermelha,
  rugido e partículas de chama.

## Billy Butcher
- **HP 35**, dano de jogador (1 de base), abre portas, neutro/agressivo: revida quem o atacar e ataca mobs hostis.
- Arma: **pé de cabra** (`hellaverse:crowbar`, 10 de dano) de perto; a partir de 12 blocos troca para a **sniper**
  (sem gastar munição). Skin própria.

## Blitzo
- **HP 17**, dano corpo a corpo 0,75 (menos que o jogador), abre portas, **hostil** a jogadores, atira de **revólver**.
  Um pouco maior que o Moxxie (86% do tamanho, contra 78%). Skin própria.

## Satan (boss)
- **HP 6666**, dano 666, **9 blocos de altura**, barra de vida vermelha, hostil a jogadores, imune a fogo.
  Skin própria (braço fino); o modelo é ampliado 5x.
- **Laser de fogo** como o do Lamplighter, mas com **60 de dano por pulso** (o do Lamplighter dá 6), alcance de 48 blocos.
- **Bolas de fogo** explosivas (potência 3, maior que a do Lamplighter).

## Bombsight (boss)
- **HP 250**, dano 45, hostil a jogadores, barra de vida amarela. Skin própria.
- **Grandes saltos** até o alvo (até 30 blocos); ao pousar há **60% de chance de explosão** (potência 3).
  Não sofre dano de queda nem da própria explosão.
- **Resistência III** permanente (reduz o dano recebido em 60%), e nenhum outro efeito. Para mudar, altere `RESISTANCE_AMPLIFIER` em `BombsightEntity`.

## Ryan
- **HP 250**, dano 35, **todo dano recebido reduzido em 19%**, **voa** e dispara laser pelos olhos (efeitos
  `compound_v:creative_flight` e `compound_v:laser_eyes_advanced`), identifica mobs hostis de longe.
- **Quebra blocos** e abre portas no caminho do alvo, **mais devagar** que o Homelander (18 ticks por bloco contra 10)
  e também mais lento ao andar. Neutro: ataca mobs hostis e revida quem o atacar. Skin própria.

## Octavia
- **HP 95**, dano 7,5, neutra: revida quem a atacar e ataca mobs hostis. Skin própria (braço fino).
- **Escudo rosa**: ao ser ferida cria uma bolha rosa (partículas) que absorve todo o dano por até 5 s ou até acumular
  30 de dano; recarga de 8 s.
- **Magia rosa**: projétil de energia rosa (8 de dano mágico, ignora armadura), até 28 blocos.

## A-Train
- **HP 75**, dano 20, **neutro**: só revida quem o atacar, mesmo correndo (não persegue mobs por conta própria). Efeito `compound_v:speedster` V e velocidade
  base de 0,6 (o dobro de um jogador correndo), persegue o alvo a 1,5x. Skin própria (braço fino).
- **Atropelamento**: correndo (mais de ~7 blocos/s), atropelar **qualquer mob** (hostil, passivo, de outros mods) ou o alvo atual (inclusive jogador) causa
  **50 de dano** e empurra o mob, no máximo uma vez por segundo por mob. Deixa um rastro de nuvem ao correr.

## Emberlynn Pinkle
- **HP 14**, dano 1, neutra: só revida quem a atacar. Skin própria (braço fino).
- O **colar** a deixa imune a projéteis (flechas, balas, foguetes, bolas de fogo...) e cada projétil detido gera um
  **campo de força amarelo** (bolha de partículas) em volta dela.

## The Deep
- **HP 67**, dano 13, **neutro**: só revida quem o atacar. Skin própria (HD 128x128).
- **Nada** muito rápido (nadar x2,5), respira debaixo d'água e tem o efeito `compound_v:deep`.
- **Afogados**: em combate invoca 3 afogados a cada 15 s (no máximo 6 ativos), que atacam o alvo.
- **Golfinhos**: na água, monta um golfinho livre por perto e o usa para perseguir o alvo.

## Carmilla
- **HP 100**, dano 24, **neutra**: só revida quem a atacar. Skin própria (braço fino).
- **Chute**: 24 de dano + empurrão e **desarma** (derruba o item da mão principal, que pode ser pego de volta após 2 s); a cada 4 s.
- **Grandes saltos** em direção ao alvo e **arremesso**: lança o oponente para longe (6 de dano), a cada 9 s.

## Valentino
- **HP 123**, dano 7, 2,3 blocos de altura, **neutro**: só revida quem o atacar. Skin própria.
- Atira com o **revólver** e solta uma **nuvem de gás vermelho** (raio de 5 blocos, 4 s, recarga de 10 s) que dá **náusea** a quem estiver nela.

## Mammon
- **Boss**, **HP 4500**, dano 26, 4 blocos de altura, hostil a jogadores. Skin própria.
- **Laser verde** (20 de dano por pulso, até 40 blocos) e **rajadas de barras/blocos de ouro** (7 projéteis, 6 de dano cada). Abre portas.

## Queen Maeve
- **HP 345**, dano 35 (com a espada de ferro), **neutra**: só revida quem a atacar. Skin própria (braço fino).
- **Imune a projéteis** (quem atirou vira alvo) e tem o efeito `compound_v:berserker`.
- **Soco** de 35 de dano que **arremessa** o oponente para trás (a cada 3 s) e **arremesso** do oponente para longe (10 de dano, a cada 9 s).

## Velvette
- **HP 120**, dano 13, **neutra**: só revida quem a atacar. Skin própria (braço fino).
- Mais rápida que um jogador (velocidade 0,4), **desvia de 75% dos projéteis** (dá um passo para o lado) e solta **leques de 6 flechas** no oponente.

## Fizz
- **HP 20**, dano 2,5, **neutro**: só revida quem o atacar. Skin própria (braço fino).
- **Estica o braço** até o alvo (feixe de partículas, 3 a 14 blocos): fere e **puxa** o oponente para perto, a cada 3 s.

## Firecracker
- **HP 55**, dano 10, **neutra**: só revida quem a atacar. Skin própria.
- **Quebra vidro e portas** que estiverem no caminho até o alvo e tem o efeito `compound_v_tweaks:firecracker`.

## Jack from Jupiter
- **HP 90**, dano 34, **neutro**: só revida quem o atacar. Voa (efeito `compound_v:creative_flight`). Skin própria (braço fino, HD).
- **Campo de força vermelho**: ao ser ferido cria uma bolha vermelha que **bloqueia todo o dano** por 5 s (recarga de 8 s; só /kill e o vazio passam).

## Vaggie
- **HP 23**, neutra: só revida quem a atacar. Skin própria (braço fino). Usa a **Lança**.
- **Estocada de longe** (3 a 9,5 blocos, 12 de dano), **empurrão** (arremessa para trás) e **arremesso** do oponente para longe.

## Translucent
- **HP 50**, dano 9, **neutro**: só revida quem o atacar. Skin própria (braço fino).
- Em combate fica **invisível** (efeito `compound_v:invisibility` + invisibilidade) e, enquanto invisível, é **imune a explosões e projéteis**.

## Starlight
- **HP 65**, dano 5, **neutra**: só revida quem a atacar. Voa (`compound_v:creative_flight`) e tem o efeito `compound_v_tweaks:starlight`. Skin própria.
- **Feixes de luz** (6 de dano por pulso, até 32 blocos): só funcionam quando há luz no local dela (luminosidade 8 ou mais).

## Millie
- **HP 14**, **neutra**: só revida quem a atacar. **Machado de netherite** (10 de dano) e velocidade maior que a de um jogador (0,4). Tamanho do Moxxie. Skin própria.

## Loona
- **HP 21**, dano 5, **neutra**: só revida quem a atacar. Mais rápida que um jogador (velocidade 0,42). Skin própria (braço fino).

## Stolas
- **Boss**, **HP 666**, dano 45, hostil a jogadores, com **Resistência III**, **-15% de todo dano recebido** e **imune a projéteis e explosões**. Skin própria.
- **Meteoros vermelhos** (20 de dano em área, sem destruir blocos), **feixes de magia roxo escuro** (12 por pulso) e **feixes de fogo** (8 por pulso).
- **Campo de força**: ao ser ferido fica **invulnerável por 5 s** (recarga de 15 s).
- **Segunda forma** com metade da vida: +50% de dano, +30% de velocidade, 6 meteoros por rodada (em vez de 3), campo de força imediato e partículas de fogo azul.

## Husk
- **HP 80**, dano 7,5, **neutro**: só revida quem o atacar. **Voa**, **teletransporta** (para perto do alvo) e joga **cartas de baralho** (7,5 de dano, a cada 1 s). Skin própria (braço fino).

## Black Noir 2
- **HP 45**, dano 8 (espada de netherite Afiação 7), **neutro**: só revida quem o atacar. **Quebra blocos** no caminho até o alvo.
- Em combate, de vez em quando fica **paralisado por 3 s** (não anda nem ataca). Skin própria.

## Mother's Milk
- **HP 35**, dano 5, **neutro**: só revida quem o atacar. Abre portas e atira de **AK-47** (alvo a mais de 12 blocos) ou **revólver** (de perto). Skin própria.

## Billy Butcher Temp-V
- **HP 140**, dano 23 (pé de cabra), **neutro**: só revida quem o atacar. Mesma skin do Billy Butcher.
- Tem o efeito `compound_v:laser_eyes_basic` (laser **amarelo** de 6 de dano por pulso) e é **imune a projéteis**.

## Black Noir Comics
- **HP 750**, dano 190, **neutro**: só revida quem o atacar. Skin própria.
- **Imune a projéteis e explosões**, tem `compound_v:laser_eyes_advanced` (laser de 20 de dano por pulso) e **agarra** o oponente que se afasta (4 a 20 blocos): puxa para perto e o prende por 1 s, a cada 4 s.

## Lúcifer
- **HP 6666**, dano 777, **neutro**: só revida quem o atacar. **Imune a projéteis e explosões**. **Voa**. Skin própria (braço fino).
- **Feixes de fogo** (12 por pulso), **feixes vermelhos** (15 por pulso) e **agarra o oponente** de perto: segura à frente e desfere 8 golpes de 25 de dano em 2 s, terminando com um arremesso (a cada 10 s).

## Hughie
- **HP 20**, **neutro**: só revida quem o atacar. Abre portas e atira de **AK-47**. Skin própria.

## Lute
- **HP 40**, **neutra**: só revida quem a atacar. **Voa** e luta com a **Espada Angelical** (16 de dano). Skin própria (braço fino).

## Swatto
- **HP 45**, dano 15, **neutro**: só revida quem o atacar. Voa (`compound_v:creative_flight`) e usa uma **elytra** (aparece nas costas). Skin própria.

## Limite de vida

O Minecraft limita a vida máxima a 1024. O mod aumenta esse limite (para 1.000.000) ao iniciar, no cliente e no servidor, para que bosses como Homelander V1 (5000), Lúcifer (6666), Beelzebub, Asmodeus, Mammon e Satan tenham a vida configurada. Se o log mostrar `Nao foi possivel encontrar o limite de vida maxima`, outro mod ou versão mudou a classe do atributo.

## Robert Vernon e a armadura Tek-Knight

- **Robert Vernon** (20 de vida): neutro, abre portas. Em combate veste a armadura Tek-Knight e recebe tudo o que ela dá (Força III, Haste V, Resistência III, imunidade a projéteis), voa em círculos acima do alvo com fogo nas costas, dispara mísseis (às vezes rajadas de 3) e mergulha para bater de perto (8 de dano base + Força III). Imune às próprias explosões. Ao morrer dropa a armadura completa, 5 blocos de esmeralda e 7 diamantes.
- **Armadura Tek-Knight** (4 peças, ~3x a netherita; o jogo limita o atributo de armadura em 30): com o conjunto completo você voa como no criativo (partículas de fogo nas costas), ganha Força III, Haste V, Resistência III e fica imune a projéteis. Tecla **R** (configurável) dispara mísseis: 50 de dano + explosão 3x a de um creeper.
- **Bombsight**: a explosão do salto agora é 12x maior (poder 36) — pode causar lag e destruição enorme.
- **Meteoros do Stolas** agora são blocos de magma.

## Andrealphus e Vassago

- **Andrealphus** (300 de vida, 15 de dano, neutro): lança projéteis de gelo (um só ou um leque de 7) e feixes de gelo; tudo com a textura do bloco de gelo. Projéteis e feixes congelam o alvo por ~4 segundos (imobiliza).
- **Vassago** (230 de vida, 30 de dano, neutro): solta feixes vermelhos (12 de dano por pulso).

## Gunpowder e Crimson Countess

- **Gunpowder** (70 de vida, 9 de dano, neutro): atira de revólver com **aimlock** (efeito do Compound V): o tiro sempre atinge o oponente dele (o alvo atual). Para um jogador com o efeito `compound_v:aimlock`, o tiro atinge o ser vivo mais próximo de onde terminaria.
- **Crimson Countess** (90 de vida, 30 de dano, neutra): voa (`creative_flight`) e solta bolas de energia explosivas (uma só ou rajada de 5).

## Great Wide Wonder, Zestial e Shockwave

- **Great Wide Wonder** (30 de vida, 5 de dano, neutra): voa (`creative_flight`).
- **Zestial** (175 de vida, 13 de dano, neutro): escala paredes, invoca aranhas (2 por vez, até 6 vivas) e solta feixes verdes (10 de dano por pulso).
- **Shockwave** (45 de vida, 6 de dano, neutro): efeito `speedster` do Compound V e corre muito rápido.

## Eagle the Archer, Striker, Crimson e Oh Father

- **Eagle the Archer** (35 de vida, neutro): arco e flecha, efeito `generic` (Compound V).
- **Striker** (25 de vida, 6 de dano, neutro): AK-47 quando o oponente está perto (menos de 14 blocos), sniper quando está longe.
- **Crimson** (14 de vida, neutro): revólver; mesma altura do Moxxie.
- **Oh Father** (70 de vida, 10 de dano corpo a corpo, neutro): efeitos `generic` e `sonic_scream`; solta gritos sônicos (3 de dano, jogam longe, quebram vidro).

## Estruturas (do Enhanced Compound V)

- **Vought Facility** (77x207x78) e **Casa Branca** (67x36x53), importadas do mod Enhanced Compound V e adaptadas: aparecem na Superfície do Overworld (planícies, savana, deserto, etc.) e nas 8 dimensões do mod (tag `hellaverse:has_vought`).
- Blocos novos: **Placa de Elevador** (`elevator_pad`: atravessável por baixo e sem dano de queda) e **Cadeira Presidencial** (`president_chair`).
- Os supes das estruturas foram trocados pelos do nosso mod: Homelander, Black Noir, A-Train, The Deep, Soldier Boy, Ryan e Billy Butcher Temp-V. O baú secreto da Vought usa a loot table `hellaverse:chests/vought_secret`.

## Super-humanos

- **Superhuman** (35 a 50 de vida, 6 a 8 de dano, neutro): cada um nasce com uma das 40 skins, vida e dano sorteados e de 1 a 3 efeitos aleatórios do Compound V / Compound V Tweaks (só efeitos que fazem sentido em mobs). Só revida e **protege aldeões e golens**: ataca quem feriu um aldeão/golem ou monstros que miram neles.

## Hellhound, Human, Imp e Sinner

Todos neutros (só revidam) e com a skin sorteada ao nascer entre as dos zips.

- **Hellhound** (25 de vida, 2 de dano, imune a fogo; 5 skins).
- **Human** (20 de vida, 1 de dano; 14 skins): aleatoriamente comum, armado (revólver, uzi, AK-47, espada de ferro ou machado de pedra) ou comerciante (clique direito para trocar; ofertas aleatórias).
- **Imp** (15 de vida, 0,5 de dano, imune a fogo, menor que o jogador; 10 skins).
- **Sinner** (20 de vida, 1,5 de dano; 7 skins).

## Cidade

- **Cidade** (`hellaverse:city`): estrutura procedural de 141x141 blocos, bem maior que uma vila: grade de 4x4 quarteirões com ruas asfaltadas, faixas, calçadas e postes de luz. Os quarteirões têm torres de apartamentos (com sacadas), arranha-céus de vidro (até 24 andares), prédios de tijolo, lojas com toldos, parques com fonte e árvores, praças com estátua e estacionamentos. Os prédios têm porta e escada de mão entre os andares.
- Surge em **planícies, taigas e florestas** (tag `hellaverse:has_city`), só em terreno seco e razoavelmente plano (o terreno é nivelado).
- Habitantes: muitos **humanos** (nas calçadas e parques) e alguns **super-humanos**.
- Em ~70% das cidades há um marco do mod ao lado (Casa Branca ou Vought Facility). Essas duas estruturas não aparecem sozinhas perto de uma cidade.

## Armas e munições

Na aba criativa (e por receita de craft). Cada tiro gasta 1 munição do tipo da arma, que fica no inventário (ou na mão secundária). No criativo não gasta. Armas automáticas atiram enquanto o botão direito estiver pressionado.

| Arma | Munição | Dano | Cadência | Alcance | Tipo |
|---|---|---|---|---|---|
| Revólver | Munição de Pistola | 12 | 0,7 s | 64 | um tiro por clique |
| Uzi | Munição de Submetralhadora | 3,5 | 0,1 s (dispersão 3°) | 40 | automática |
| AK-47 | Munição de Fuzil | 6 | 0,15 s (dispersão 1,5°) | 64 | automática |
| Sniper | Munição de Sniper | 40 | 2 s | 160 | um tiro por clique |
| RPG | Foguete de RPG | explosão (força 3,5) | 3 s | foguete | um tiro por clique |

**Espada Angelical** (corpo a corpo, aba criativa): 16 de dano, usa a textura `katana2.png`.

**Lança** (corpo a corpo, aba criativa): 12 de dano e alcance de ~10 blocos (alcance de entidade +7).

As balas são de acerto instantâneo e contam como projéteis: Black Noir e Homelander são imunes a elas. O foguete do RPG explode, então Black Noir só leva 10% do dano. Os números ficam em `ModItems.java` (`GunItem.Stats`).

Receitas de munição: Pistola = lingote de cobre + pólvora (8); Submetralhadora = 3 pepitas de ferro + pólvora (12); Fuzil = lingote de ferro + pólvora (10); Sniper = lingote de ferro + 2 pólvoras (5); Foguete = TNT + lingote de ferro + pólvora (2). As armas usam lingotes de ferro, redstone, gravetos, bloco de ferro (AK-47, Sniper, RPG) e TNT (RPG).

## Como viajar (provisório)

Na aba criativa **The Boys Hellaverse** há uma **Chave** por anel. Botão direito com a chave leva para o anel (mesmas coordenadas X/Z). Usar a chave dentro do anel volta ao Overworld. Portais de verdade ficam para uma próxima etapa.

Também funciona por comando: `/execute in hellaverse:orgulho run tp @s ~ 100 ~`

## Compilar

Precisa de Java 17.

```
./gradlew build        # jar em build/libs/
./gradlew runClient    # abre o Minecraft para testar
```

Para testar com `runClient`, coloque os jars do Compound V, Compound V Tweaks e GeckoLib em `run/mods/`.

Cada push também compila no GitHub Actions; o jar fica em *Actions → Build → Artifacts*.

## Adicionar uma nova dimensão

1. Adicione uma entrada em `tools/rings.py` (cores, mobs, features).
2. Adicione o enum correspondente em `src/main/java/com/hellaverse/Ring.java`.
3. Rode `python3 tools/generate_assets.py` (precisa de Pillow). Ele gera dimensão, bioma, bloco, chave, texturas e traduções.

## Estrutura

- `registry/`: blocos, itens, aba criativa, features e gerador de chunks.
- `worldgen/`: `RingChunkGenerator`, `VolcanoFeature`, `FarmFeature`.
- `entity/`, `event/`: Black Noir, Homelander, Kimiko, os goals de IA (laser, quebra de blocos) e a furtividade.
- `client/`: céu do Orgulho (pentagrama) e renderers dos personagens.
- `tools/`: gerador de dados e texturas.
