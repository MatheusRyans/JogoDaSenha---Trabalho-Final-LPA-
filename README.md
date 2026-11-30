# 🔐 Jogo da Senha (Mastermind) em Java

Trabalho final da disciplina **Lógica de Programação e Algoritmos** (UCSAL).

Implementação em Java, com interface de texto, do clássico jogo da senha (*Mastermind*), criado por Mordechai Meirowitz. O computador sorteia uma senha secreta e o jogador tem **10 tentativas** para descobri-la.

## 🎮 Como funciona

- A senha tem **4 dígitos**, cada um de **1 a 6**, e é sorteada aleatoriamente pelo programa.
- Dígitos repetidos podem aparecer na senha.
- A cada tentativa, o programa mostra:
  - **Dígitos corretos**: número certo na posição certa;
  - **Dígitos deslocados**: número que existe na senha, mas está em outra posição.
- O jogo termina quando:
  - o jogador acerta a senha e **vence**; ou
  - as 10 tentativas acabam e o **computador vence**.

### Exemplo

```
Senha correta: 1 1 3 5

Tentativa 1: 1 1 1 1
Senha digitada: 1 1 1 1
Digitos corretos: 2
Digitos deslocados: 0

Tentativa 2: 1 1 2 3
Senha digitada: 1 1 2 3
Digitos corretos: 2
Digitos deslocados: 1
```

## ▶️ Como executar

Pré-requisito: [JDK](https://www.oracle.com/java/technologies/downloads/) 8 ou superior instalado.

```bash
cd src
javac Main.java
java Main
```

Digite os 4 números separados por espaço, por exemplo `1 2 3 4`, e pressione Enter. Se você digitar um valor fora de 1 a 6, o programa avisa e pede o número de novo.

## 🧠 Estrutura do código

O programa fica no arquivo `src/Main.java` e é dividido nestes métodos:

| Método | O que faz |
|---|---|
| `main` | Sorteia a senha, controla as 10 tentativas e mostra o resultado final |
| `lerTentativa` | Lê os 4 números digitados e valida se estão entre 1 e 6 |
| `contarCorretos` | Conta os dígitos certos na posição certa |
| `contarDeslocados` | Conta os dígitos certos em posição errada, sem contar repetidos duas vezes |

A senha e a tentativa ficam guardadas em dois **vetores de 4 posições**, como pede o enunciado.

Para contar os deslocados, o programa primeiro marca como "usados" os dígitos que já estão na posição certa. Depois, cada dígito restante da tentativa só pode ser casado com um dígito ainda livre da senha. Assim, números repetidos são contados corretamente.

## 🛠️ Tecnologias

- Java
- `java.util.Scanner` para ler o teclado
- `java.util.Random` para sortear a senha

## 👥 Equipe

- Matheus Ryan
- Iago Alcântara
- José Gabriel 

----

Professora: Christianne Orrico Dalforno
