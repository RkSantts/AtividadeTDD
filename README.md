# Atividade TDD

Exercícios de desenvolvimento orientado a testes (TDD) em Java: classes simples de domínio com testes unitários em JUnit 5, organizados por nível de dificuldade.

## Tecnologias

- Java 22
- Maven
- JUnit Jupiter 5.10.0 (testes)

## Classes (`src/main/java/`)

- `Calculadora` — somar, subtrair, multiplicar e dividir
- `Aluno` — cálculo de média e verificação de aprovação
- `Item` e `Carrinho` — adicionar/remover itens e calcular o total
- `Venda` — desconto, incluindo cliente VIP
- `SistemaLogin` — cadastro e autenticação de usuários

## Testes (`src/test/java/`)

Os testes estão separados em níveis progressivos:

- `TesteNivel1.java`
- `TesteNivel2.java`
- `TesteNivel3.java`
- `TesteNivel4.java`

## Como rodar

Pré-requisitos: JDK 22 e Maven instalados. O projeto é de exercícios e testes, sem aplicação executável; para compilar e rodar a suíte:

```bash
mvn test
```
