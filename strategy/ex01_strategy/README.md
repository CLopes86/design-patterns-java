# ⚔️ Dynamic Behavior Injection (Strategy Pattern)

## 🎯 Objetivo
Demonstrar a aplicação básica do padrão **Strategy** para eliminar estruturas condicionais complexas e permitir a troca de algoritmos em tempo de execução (Runtime).

## 🧩 Cenário (Simulação de Combate)
Num sistema de jogo, uma unidade (`Soldado`) precisa de utilizar diferentes ferramentas (`Arma`) durante o ciclo de vida da aplicação.
Em vez de codificar a lógica da arma dentro do Soldado (acoplamento forte), utilizamos interfaces para desacoplar a "Ação" do "Ator".

## 🏗️ Arquitetura
* **Contexto:** `Soldado` (Mantém uma referência para a interface).
* **Abstração:** `Arma` (Define o contrato `usarArma()`).
* **Implementações:** `Faca`, `Pistola` (Lógica concreta).

## 💡 Conceitos Aplicados
* **Polimorfismo:** O Soldado interage com a abstração, desconhecendo a implementação real.
* **Injeção de Dependência:** A arma é fornecida ao soldado externamente (via construtor ou setter).
