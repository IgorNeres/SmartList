# 🛒 smartList — Lista de Compras Inteligente

Sistema desktop desenvolvido em **Java** e **Java Swing** para planejamento de compras, controle orçamentário por categoria, catálogo de produtos e persistência de listas em arquivos de texto (`.txt`).

Projeto desenvolvido para a disciplina de **Programação Orientada a Objetos** do curso de **Engenharia de Software** da **Universidade Federal do Ceará (UFC) – Campus Quixadá**.

---

## 📋 Sobre o Projeto

O **smartList** resolve o problema da desorganização nas compras domésticas e do estouro de orçamento no supermercado. A aplicação permite montar listas mistas (itens contabilizados por **unidade** ou por **peso em kg**), acompanhar em tempo real o valor já colocado no carrinho versus o valor planejado, comparar histórico de preços no catálogo e reutilizar listas prontas por meio de modelos salvos localmente.

---

## ✨ Principais Funcionalidades

* **Lista Atual (`PainelPrincipal`):**
  * Adição, edição, remoção e marcação de coleta (`coletado = true/false`) dos itens da compra.
  * Cálculo automático do total planejado, total já coletado no carrinho e quantidade de itens pendentes.
  * Cadastro rápido com validação de domínio em tempo real via `ModalCadastrarItemCompra`.
* **Orçamento & Custos (`PainelOrcamento`):**
  * Definição de teto orçamentário global e metas de gasto por categoria (`ModalConfigurarMetas`).
  * Indicadores visuais de saldo disponível, progresso de consumo e alertas quando os gastos se aproximam ou ultrapassam o limite estipulado.
* **Catálogo de Itens (`PainelCatalogoItens`):**
  * Base pesquisável por nome, marca ou código, com filtro por departamento e limpeza rápida.
  * Painel lateral com histórico de compras anteriores, preço médio, variação percentual e envio direto para a lista atual.
  * Suporte a importação de itens via `.csv` e cadastro de novos produtos.
* **Listas Salvas & Modelos (`PainelListasSalvas`):**
  * Gerenciamento de modelos reutilizáveis e listas arquivadas em `.txt`.
  * Pré-visualização lateral do conteúdo do arquivo (itens, quantidades, data/hora e valor estimado) antes de carregar na lista ativa.
  * Operações de criar novo modelo, importar, exportar, renomear, duplicar e excluir registros.

---

## ▶️ Como Executar o Projeto

Para executar o **smartList**, é necessário ter instalado:

- **JDK 25** ou superior compatível com a configuração do projeto.
- **Eclipse IDE** com suporte a projetos Java e Maven.

### 1. Clonar o repositório

Abra o terminal e execute:

```bash
git clone https://github.com/IgorNeres/SmartList.git
```

### 2. Importar o projeto no Eclipse

1. Abra o Eclipse.
2. Acesse **File → Import**.
3. Selecione **Maven → Existing Maven Projects**.
4. Clique em **Next**.
5. Em **Root Directory**, selecione a pasta `Projeto` do repositório clonado.
6. Marque o arquivo `pom.xml` e clique em **Finish**.

### 3. Atualizar as dependências

Após importar o projeto:

1. Clique com o botão direito sobre o projeto.
2. Selecione **Maven → Update Project**.
3. Marque a opção **Force Update of Snapshots/Releases**.
4. Clique em **OK**.

O Maven será responsável por baixar automaticamente as bibliotecas utilizadas pelo sistema.

### 4. Executar a aplicação

1. No **Package Explorer**, expanda `src`.
2. Abra o pacote `view`.
3. Localize o arquivo `PainelPrincipal.java`.
4. Clique com o botão direito sobre ele.
5. Selecione **Run As → Java Application**.

A interface gráfica do **smartList** será inicializada.

> **Importante:** execute a classe `PainelPrincipal.java` para abrir a aplicação gráfica. A classe `Exec.java`, localizada no pacote `app`, é destinada aos testes e à validação das regras de negócio pelo console.

---

## 🧠 Conceitos de POO Aplicados

| Conceito | Implementação no Projeto |
| :--- | :--- |
| **Abstração e Herança** | A classe abstrata `ItemCompra` define atributos e comportamentos comuns (nome, categoria, status de coleta), sendo especializada pelas classes concretas `ItemUnidade` e `ItemPorPeso`. |
| **Interface e Polimorfismo** | A interface `Orcavel` padroniza o cálculo de subtotal (`calcularSubtotal()`), permitindo que listas e relatórios financeiros processem itens por unidade e por peso de forma uniforme. |
| **Encapsulamento** | Proteção do estado interno dos itens e da `ListaCompras`, expondo métodos controlados como `alternarColetado()` e validações de integridade. |
| **Coleções (`Collections`)** | Uso de `List` e `ArrayList` para gerenciamento dinâmico dos itens da lista, histórico de preços, filtros em tempo real e sincronização com componentes `JTable`. |
| **Exceções Personalizadas** | Tratamento semântico de regras de negócio por meio de `ValorInvalidoException`, `ItemDuplicadoException`, `SaldoInsuficienteException` e `FormatoArquivoException`. |
| **Persistência em Arquivo** | Leitura e escrita estruturada em arquivos `.txt` através da classe `GerenciadorArquivos`, preservando tipos de item, preços e status de coleta. |

---

## 📁 Estrutura do Projeto

```text
SmartList/
└── Projeto/
    ├── pom.xml
    ├── com.miglayout.core_11.4.3.jar
    ├── com.miglayout.swing_11.4.3.jar
    └── src/
        ├── module-info.java
        ├── app/
        │   └── Exec.java                      # Testes e validação das regras de negócio no console
        ├── model/
        │   ├── Orcavel.java                   # Interface para itens calculáveis no orçamento
        │   ├── ItemCompra.java                # Classe abstrata base dos itens
        │   ├── ItemUnidade.java               # Especialização para itens por unidade
        │   └── ItemPorPeso.java               # Especialização para itens por peso (kg)
        ├── exception/
        │   ├── ListaCompras.java              # Regras de negócio e coleção da lista ativa
        │   ├── ValorInvalidoException.java    # Exceção para valores <= 0 ou campos vazios
        │   ├── ItemDuplicadoException.java    # Exceção para itens já existentes na lista
        │   ├── SaldoInsuficienteException.java# Exceção para estouro de orçamento
        │   └── FormatoArquivoException.java   # Exceção para erros de leitura/estrutura em .txt
        ├── persistence/
        │   └── GerenciadorArquivos.java       # Exportação e importação de listas (.txt)
        ├── view/
        │   ├── PainelPrincipal.java           # Tela principal (Lista Atual)
        │   ├── PainelOrcamento.java           # Tela de Orçamento & Custos
        │   ├── PainelCatalogoItens.java       # Tela de Catálogo de Itens
        │   ├── PainelListasSalvas.java        # Tela de Modelos e Listas Salvas
        │   ├── ModalCadastrarItemCompra.java  # Modal de cadastro/validação de ItemCompra
        │   └── ModalConfigurarMetas.java      # Modal de configuração de teto e metas
        └── images/
            └── logo-smartlist.jpg             # Identidade visual da aplicação


            
