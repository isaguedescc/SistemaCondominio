# ⚡ Gestão de Condomínio – Conta de Energia

Projeto da disciplina **Programação Orientada a Objetos** do curso de **Análise e Desenvolvimento de Sistemas – IFTO**.

O sistema é a primeira etapa de um software de gestão de condomínios: ele permite gerenciar as **contas de energia** de um conjunto de imóveis, calculando valores, comparando meses e gerando relatórios.

---

## 📋 Sumário

- [Funcionalidades](#-funcionalidades)
- [Regras de negócio](#-regras-de-negócio)
- [Diagrama de classes](#-diagrama-de-classes)
- [Estrutura do projeto](#-estrutura-do-projeto)
- [Classes e responsabilidades](#-classes-e-responsabilidades)
- [Como executar](#-como-executar)
- [Menu do sistema](#-menu-do-sistema)
- [Conceitos de POO aplicados](#-conceitos-de-poo-aplicados)
- [Autor](#-autor)

---

## ✅ Funcionalidades

Para cada imóvel, o sistema permite:

- Exibir o **resumo anual** (consumo e valor de cada conta dos 12 meses);
- Exibir o **resumo de um mês específico**;
- Calcular o **valor médio** das contas dos últimos 12 meses;
- **Comparar** duas contas para saber qual foi a mais cara;
- Listar as contas com **valor acima da média** do período;
- Descobrir o **valor da conta mais cara** dos últimos 12 meses.

---

## 📐 Regras de negócio

| Regra | Descrição |
|---|---|
| Leituras | Cada conta é composta pela leitura do medidor do mês atual e do mês anterior |
| Consumo | `consumo (kWh) = leitura atual − leitura anterior` |
| Validação | A leitura atual **não pode ser menor** que a leitura anterior |
| Tarifa básica | R$ 0,92 por kWh |
| Valor do consumo | `valor do consumo = consumo × 0,92` |
| Iluminação pública | 2,5% sobre o valor do consumo |
| ICMS | 22% sobre a soma do valor do consumo com a iluminação pública |
| Isenção | Consumo **abaixo de 90 kWh**: não há impostos nem contribuições, cobra-se apenas o valor do consumo |

**Cálculo do valor total (consumo ≥ 90 kWh):**

```
valorConsumo = consumo × 0,92
subtotal     = valorConsumo × 1,025      (consumo + 2,5% de iluminação pública)
valorTotal   = subtotal × 1,22           (subtotal + 22% de ICMS)
```

Cada imóvel possui um **código de registro numérico** e armazena as contas dos **12 últimos meses**.

---

## 🧩 Diagrama de classes

A seguir apresenta-se o diagrama de classes UML do sistema, desenvolvido para representar sua estrutura e os relaciomanetos entre classes.

![Diagrama UMl](Gestao_de_Codominio_ContaEnergia_UML.png)

Resumo dos relacionamentos:

- `ContaEnergia` **implementa** a interface `Conta` (realização);
- `Imovel` **possui** várias `ContaEnergia` (agregação, 1 imóvel para muitas contas).

---

## 🏗️ Classes e responsabilidades

### `Conta` (interface)
Define o contrato de qualquer conta do condomínio:
- `float valorTotal()`: calcula o valor a ser pago.

### `ContaEnergia` (implementa `Conta`)
Representa a conta de energia de um mês.
- **Atributos:** `mesReferencia`, `mesAtual`, `mesAnterior`, `consumoKwh`;
- **Métodos principais:**
  - `consumoKwh()`: calcula o consumo pela diferença entre as leituras;
  - `valorTotal()`: aplica a tarifa, a contribuição de iluminação pública e o ICMS, respeitando a isenção para consumo abaixo de 90 kWh;
  - `toString()`: gera o resumo da conta (mês de referência, consumo e valor).

### `Imovel`
Representa um imóvel do condomínio e guarda a lista das contas dos 12 últimos meses.
- **Atributos:** `codigo`, lista de `ContaEnergia`;
- **Métodos principais:**
  - `calculoValorMedio()`: valor médio das contas;
  - `valorAcimaMedia()`: resumo das contas acima da média;
  - `contaMaisCara()`: valor da conta mais cara;
  - `resumo(String mesRef)`: resumo de um mês específico;
  - `resumoAnual()`: resumo dos 12 meses;
  - `mesProcurado(String mes)`: busca uma conta pelo mês de referência;
  - `comparaContas(String mes1, String mes2)`: informa qual das duas contas é a mais cara.

### `App`
Classe principal. Cria os dados de exemplo de forma fixa (12 contas e um imóvel), faz a "autenticação" pelo código do imóvel e apresenta o menu interativo no console.

---

## ▶️ Como executar

### Pré-requisitos

- [JDK](https://adoptium.net/) 11 ou superior instalado;
- (Opcional) uma IDE como NetBeans, IntelliJ IDEA ou Eclipse.

### Pela linha de comando

```bash
# 1. Clone o repositório
git clone https://github.com/SEU-USUARIO/NOME-DO-REPOSITORIO.git
cd NOME-DO-REPOSITORIO

# 2. Compile
javac -d out src/sistemacondominio/*.java src/App/*.java

# 3. Execute
java -cp out App.App
```

### Por uma IDE

1. Importe o projeto (ou abra a pasta `src`);
2. Execute a classe `App.java` (método `main`).

---

## 🖥️ Menu do sistema

Ao iniciar, o sistema pede o **código do imóvel** (no exemplo, o imóvel cadastrado tem o código `1`). Depois, exibe o menu:

```
Gestão - Conta de Energia
Digite o código do seu imovel:
1
Seja bem-vindo(a)!
-------------------------
Menu
-------------------------
1 - Resumo Anual
2 - Resumo de um mês específico
3 - Valor médio dos últimos 12 meses
4 - Comparar contas
5 - Resumo das contas acima do valor médio
6 - Conta mais cara
7 - Sair
Digite o número da opção desejada:
```

Nas opções 2 e 4, digite o nome do mês a ser pesquisado(Note: o código aceita letras maiusculas ou minuscula).
---

## 🎓 Conceitos de POO aplicados

- **Classes e objetos**: `ContaEnergia`, `Imovel` e `App`;
- **Encapsulamento**: atributos privados com acesso por *getters* e *setters*;
- **Interface**: `Conta` define o contrato de `valorTotal()`;
- **Polimorfismo**: `ContaEnergia` implementa `valorTotal()` por meio de `@Override`;
- **Associação/agregação**: um `Imovel` possui uma lista de `ContaEnergia`;
- **Coleções**: uso de `List` e `ArrayList` para armazenar as contas e os imóveis.

---

## 👩‍💻 Autor

**Isadora Aparecida G. Cavalcante**  [![GitHub](https://img.shields.io/badge/GitHub-isaguedescc-181717?logo=github)](https://github.com/isaguedescc)
