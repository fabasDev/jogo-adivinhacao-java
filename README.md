# Jogo de Adivinhação em Java

Jogo de terminal em que o computador sorteia um número de 1 a 100 e o jogador tem 5 tentativas para descobrir qual é.

## Sobre o projeto

Este é o meu primeiro projeto em Java. Eu o fiz sem ajuda de IA, como forma de praticar o que aprendi no curso **Java: criando sua primeira aplicação**, da Alura.

## Como funciona

1. O programa sorteia um número secreto entre 1 e 100.
2. O jogador digita um número.
3. Se o número for maior ou menor que o secreto, o programa informa a direção e conta uma tentativa.
4. Se o número for menor que 1 ou maior que 100, o programa pede um novo número sem contar tentativa.
5. O jogo termina quando o jogador acerta ou quando usa as 5 tentativas.

## Tecnologias

- Java 21
- Classes `Scanner` (leitura do teclado) e `Random` (sorteio), do pacote `java.util`

## Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/fabasDev/JogoAdivinhaçãoJava.git
   ```
2. Abra a pasta no IntelliJ IDEA (ou em outra IDE Java).
3. Execute a classe `Main`.

## Estrutura

```
src/
└── Main.java
```

## Aprendizados

- Uso de variáveis e atualização de valores dentro de um `while`
- Condições com `if`, `else if` e `else`, e a importância da ordem em que elas são testadas
- Operadores lógicos `&&` e `||` para combinar condições
- Leitura de dados do usuário com `Scanner`
- Sorteio de números com `Random`
- Uso do `break` para encerrar um laço antes da hora

## Autor

Fabrício Castilho Gabriel Buelta
