# Sistema de Folha de Pagamento em Java

Projeto de console para praticar orientação a objetos em Java. O programa cadastra colaboradores de três tipos, calcula salários e apresenta a folha de pagamento e um resumo.

## Funcionalidades

- Cadastro de colaborador padrão, comissionado e de produção.
- Geração da folha com os dados e o salário final de cada colaborador.
- Resumo com quantidade de colaboradores, total e média salarial.
- Validação de matrícula positiva e única, nome obrigatório e valores válidos.
- Aceita vírgula ou ponto nos centavos, sem separador de milhar. Exemplos: `1500,50` ou `1500.50`.

## Regras de cálculo

O salário base é R$ 2.000,00.

- **Padrão:** salário base.
- **Comissionado:** salário base + vendas × percentual de comissão ÷ 100.
- **Produção:** salário base + quantidade de peças × valor por peça.

## Estrutura

```text
src/
├── Colaborador.java
├── ColaboradorPadrao.java
├── ColaboradorComissionado.java
├── ColaboradorProducao.java
├── FolhaPagamento.java
├── EntradaConsole.java
└── Principal.java
```

- `Colaborador`: classe abstrata com os dados comuns e o contrato de cálculo.
- `ColaboradorPadrao`, `ColaboradorComissionado` e `ColaboradorProducao`: implementam as regras específicas de cada tipo.
- `FolhaPagamento`: mantém a lista de colaboradores e calcula total e média.
- `EntradaConsole`: centraliza leitura e validação dos dados digitados.
- `Principal`: coordena o menu e as opções do programa.

## Requisitos

- JDK 11 ou superior.
- Terminal ou Visual Studio Code.

## Como executar

Na pasta do projeto, execute:

```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Principal
```

> Observação: o projeto usa `double` para manter o foco didático em orientação a objetos. Em um sistema financeiro de produção, é recomendável usar `BigDecimal` para valores monetários e criar testes automatizados.
