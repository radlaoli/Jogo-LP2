# Aventura Solo

Jogo de aventura em texto jogado por uma API REST: o aventureiro enfrenta inimigos em três cenários, usa itens, cumpre missões e escolhe seu caminho em uma árvore binária de decisões.

## Requisitos

- Java 17

## Como executar

```bash
./mvnw spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

## Como rodar os testes

```bash
./mvnw test
```

## Exemplo de jogo

Com a aplicação rodando, em outro terminal (ou no Postman):

```bash
curl localhost:8080/aventureiro
curl localhost:8080/cenario/inimigos

curl -X POST localhost:8080/cenario/avancar

curl -X POST localhost:8080/combate/atacar/Goblin%20Batedor
curl -X POST localhost:8080/combate/atacar/Lobo%20Sombrio

curl -X POST localhost:8080/aventureiro/descansar/20
curl -X POST localhost:8080/cenario/avancar

curl localhost:8080/decisao
curl -X POST localhost:8080/decisao/esquerda
curl -X POST localhost:8080/decisao/direita
curl localhost:8080/decisao/arvore
```

## Endpoints

| Método | Rota | Ação |
|---|---|---|
| GET | `/aventureiro` | Consulta o aventureiro |
| POST | `/aventureiro/{nome}?classe=GUERREIRO\|MAGO` | Cria um novo aventureiro |
| POST | `/aventureiro/dano/{dano}` | Aplica dano ao aventureiro |
| POST | `/aventureiro/descansar/{quantidade}` | Recupera energia |
| POST | `/aventureiro/usar-item/{nomeItem}` | Usa um item do inventário |
| POST | `/aventureiro/concluir-missao` | Conclui a missão ativa |
| GET | `/aventureiro/inventario` | Lista os itens do inventário |
| GET | `/aventureiro/inventario/raridade/{raridade}` | Filtra itens por raridade |
| GET | `/aventureiro/inventario/valor-total` | Soma o valor dos itens |
| GET | `/cenario` | Consulta o cenário atual |
| GET | `/cenario/todos` | Lista todos os cenários |
| GET | `/cenario/inimigos` | Lista os inimigos vivos do cenário |
| GET | `/cenario/inimigos/{nome}` | Busca um inimigo do cenário |
| POST | `/cenario/avancar` | Avança para o próximo cenário |
| POST | `/cenario/reiniciar` | Reinicia os cenários |
| POST | `/combate/atacar/{nomeInimigo}` | Ataca um inimigo do cenário |
| POST | `/missao/pocao` | Cria uma missão com poção de recompensa (parâmetros na query) |
| POST | `/missao/aceitar/{titulo}` | Aceita uma missão |
| GET | `/missao` | Lista as missões |
| GET | `/decisao` | Consulta a situação atual da história |
| POST | `/decisao/esquerda` | Escolhe a opção da esquerda |
| POST | `/decisao/direita` | Escolhe a opção da direita |
| POST | `/decisao/reiniciar` | Reinicia a história |
| GET | `/decisao/arvore` | Mostra altura, total de nós e total de finais da árvore |
