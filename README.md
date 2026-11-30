
<div align="center">

# 📦 ESTOQUE FÁCIL

### Sistema de Gestão de Estoque, Vendas e Pedidos

![Java](https://img.shields.io/badge/Java-17-0B3D66?style=for-the-badge&logo=openjdk)
![Swing](https://img.shields.io/badge/Java-Swing-2196F3?style=for-the-badge)
![Eclipse](https://img.shields.io/badge/Eclipse-IDE-103B66?style=for-the-badge&logo=eclipseide)
![IBMR](https://img.shields.io/badge/IBMR-A3-2196F3?style=for-the-badge)

**Organização, tecnologia e praticidade para pequenos negócios.**

</div>

---

## 📖 Sobre o projeto

O EstoqueFácil é um sistema desenvolvido em Java para facilitar o controle de estoque, vendas e pedidos de pequenos estabelecimentos comerciais.

O projeto busca substituir registros manuais por uma ferramenta digital simples, intuitiva e organizada.

Desenvolvido para a avaliação A3 do Centro Universitário IBMR.

## 🎯 Objetivos

- Melhorar a organização dos produtos.
- Automatizar o controle de entradas e saídas.
- Reduzir erros no estoque.
- Identificar produtos que precisam de reposição.
- Facilitar o acompanhamento das vendas e dos pedidos.
- Auxiliar na tomada de decisões.

## 🚀 Funcionalidades

| Módulo | Descrição |
|---|---|
| 📊 Dashboard | Painel de indicadores e gráficos |
| 📦 Produtos | Cadastro, edição e pesquisa |
| 🔄 Movimentações | Controle de entradas e saídas |
| 💰 Vendas | Registro de vendas e faturamento |
| 🛒 Pedidos | Acompanhamento de pedidos |
| 🔔 Alertas | Identificação de estoque baixo |
| 📅 Resumo diário | Consulta dos resultados por dia |
| 📈 Resumo mensal | Acompanhamento mensal |
| 📋 Relatórios | Consulta e exportação de informações |
| 💾 Backup | Cópias de segurança dos dados |

## 🔄 Fluxograma do sistema

```mermaid
flowchart TD
    A[EstoqueFácil] --> B[Painel de controle]
    B --> C[Produtos]
    B --> D[Movimentações]
    B --> E[Pedidos]
    C --> F[Cadastro e consulta]
    D --> G[Entradas e saídas]
    G --> H[Atualização do estoque]
    H --> I{Estoque baixo?}
    I -->|Sim| J[Alerta de reposição]
    I -->|Não| K[Estoque normal]
    J --> L[Relatórios]
    K --> L
    E --> L
    L --> M[Resumo diário]
    L --> N[Resumo mensal]

    classDef azul fill:#103B66,color:#fff,stroke:#2196F3
    classDef claro fill:#2196F3,color:#fff,stroke:#103B66
    class A,B,L azul
    class C,D,E,F,G,H,M,N claro
```

## 📊 Demonstração gráfica

Exemplo fictício de controle de estoque de cadernos.

```mermaid
xychart-beta
    title "Movimentação de estoque"
    x-axis ["Inicial", "Venda 1", "Venda 2"]
    y-axis "Quantidade" 0 --> 25
    bar [20, 13, 9]
    line [10, 10, 10]
```

A linha representa o estoque mínimo de 10 unidades.

| Operação | Quantidade |
|---|---:|
| Estoque inicial | 20 |
| Primeira venda | 7 |
| Segunda venda | 4 |
| Estoque restante | 9 |
| Estoque mínimo | 10 |

**Resultado:** alerta de necessidade de reposição.

## 💻 Tecnologias utilizadas

- Java 17
- Java Swing
- Eclipse IDE
- Programação orientada a objetos
- ArrayList
- Manipulação de arquivos
- Git e GitHub

## 🏗️ Arquitetura do projeto

```mermaid
flowchart LR
    A[Aplicacao.java] --> B[TelaGrafica.java]
    B --> C[Estoque.java]
    C --> D[Produto.java]
    B --> E[Relatorio.java]
    E --> C

    classDef azul fill:#103B66,color:#fff
    class A,B,C,D,E azul
```

## 📁 Organização das classes

| Classe | Responsabilidade |
|---|---|
| Aplicacao.java | Inicialização do sistema |
| Estoque.java | Regras de negócio e movimentações |
| Produto.java | Informações dos produtos |
| Relatorio.java | Cálculos e relatórios |
| TelaGrafica.java | Interface gráfica e interação |

## ▶️ Como executar

1. Clique em Code e Download ZIP.
2. Extraia os arquivos.
3. Abra o Eclipse IDE.
4. Crie um projeto Java.
5. Crie o pacote estoquefacil.
6. Adicione os cinco arquivos Java ao pacote.
7. Abra TelaGrafica.java.
8. Selecione Run As e Java Application.

**Requisito:** Java 17 ou superior.

## 🔒 Ética e segurança

O projeto considera a proteção das informações, a privacidade dos usuários, o uso responsável dos dados e a realização de cópias de segurança.

A versão acadêmica utiliza armazenamento local. Autenticação de usuários e integração com a nuvem são possibilidades futuras.

## 💡 Empreendedorismo digital

O EstoqueFácil pode contribuir para a redução de desperdícios, melhoria do atendimento, organização das compras e controle das vendas de pequenos negócios.

## 👥 Desenvolvedores

- Brian Saillot Soares Pena
- Cristiano Souza Farias
- Maria de Fátima Nobre
- Luiz Antonio Lopes de Oliveira

## 🎓 Informações acadêmicas

| Informação | Identificação |
|---|---|
| Instituição | Centro Universitário IBMR |
| Curso | Análise e Desenvolvimento de Sistemas |
| Disciplina | Exploração Digital e Fundamentos Tecnológicos |
| Professor | Valadão |
| Avaliação | A3 |
| Ano | 2026 |

---

<div align="center">

### 📦 EstoqueFácil

**Transformando a gestão de pequenos negócios através da tecnologia.**

Projeto acadêmico — IBMR — 2026

</div>
