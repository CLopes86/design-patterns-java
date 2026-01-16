# ☕ Java Design Patterns: Architecture & Clean Code

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Design Patterns](https://img.shields.io/badge/Design_Patterns-Active-brightgreen?style=for-the-badge)
![Code Quality](https://img.shields.io/badge/Clean_Code-SOLID-blue?style=for-the-badge)

> **"A boa arquitetura de software não é sobre fazer funcionar. É sobre fazer um sistema que seja fácil de manter e evoluir."**

## 🚀 Sobre o Projeto
Este repositório documenta a implementação prática de **Padrões de Desenho (Design Patterns)** clássicos para resolver problemas complexos de escalabilidade e manutenção de software.

O foco não é apenas escrever código que compila, mas aplicar os princípios **SOLID** para criar sistemas desacoplados, testáveis e robustos.

---

## 🏗️ Padrões Implementados

### 🛡️ 1. Strategy Pattern (Estratégia)
**O Fim dos `if/else` Infinitos.**

* **📍 O Problema:** Sistemas rígidos onde a alteração de um comportamento (ex: algoritmo de ordenação, tipo de ataque num jogo, cálculo de taxas) exige a modificação da classe principal, violando o princípio *Open/Closed*.
* **✅ A Solução:** Utilização de **Composição** e **Polimorfismo**. O comportamento é encapsulado em interfaces, permitindo a "injeção" e troca de algoritmos em tempo de execução (Runtime).
* **📂 Código:** `/strategy`
    * *Cenário A:* Sistema de Combate Modular (Troca de armas/comportamentos dinâmica).
    * *Cenário B:* Simulação de IA de Inimigos (Comportamentos plugáveis).

### 🏨 2. Visitor Pattern (Visitante)
**Adicionar Funcionalidades sem Tocar no Código Legado.**

* **📍 O Problema:** Necessidade de adicionar novas operações (ex: relatórios, manutenção, validações) a uma estrutura de objetos estável (ex: Elevadores, Sistema de Arquivos) sem alterar as classes originais.
* **✅ A Solução:** Separação entre o **Algoritmo** e a **Estrutura de Dados**. Utilização de *Double Dispatch* para permitir que novos "visitantes" executem lógica sobre os objetos sem que estes precisem de ser modificados.
* **📂 Código:** `/visitor` (Em desenvolvimento)

---

## 🔧 Tecnologias e Conceitos
* **Linguagem:** Java 17+
* **Princípios:** SOLID (Sufixo nos interfaces, Liskov Substitution, Dependency Inversion).
* **Conceitos:** Polimorfismo, Encapsulamento, Injeção de Dependências.

---

## 📬 Contacto
Estou constantemente a explorar a Engenharia de Software e Arquitetura de Sistemas.
Se tiveres sugestões de refatorização ou quiseres discutir padrões:

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-blue?style=flat&logo=linkedin)](https://www.linkedin.com/in/cesaltino-lopes-55274b176/)
[![Email](https://img.shields.io/badge/Email-c.lopes46cv%40gmail.com-red?style=flat&logo=gmail&logoColor=white)](mailto:c.lopes46cv@gmail.com)
