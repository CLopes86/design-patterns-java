# 🤖 Modular Entity System (Game Dev Strategy)

## 🎯 Objetivo
Resolver o problema da explosão de classes causado pela herança múltipla ou profunda. Este exercício demonstra como criar entidades complexas através de **Composição**.

## 🚩 O Problema Original
Num sistema de RPG ou simulação, criar classes como `InimigoComBazucaQueCorreLinear` torna-se insustentável. A manutenção torna-se impossível se quisermos adicionar um novo tipo de movimento.

## ✅ A Solução (Strategy + Composição)
Implementação de um sistema modular onde a entidade `Inimigo` é composta por "slots" de comportamento:
1.  **Movimento:** (`Linear`, `Perseguidor`...)
2.  **Armamento:** (`Bazuca`, `Pistola`...)
3.  **Pontaria:** (`Direto`, `Sniper`...)

## 🛠️ Detalhes Técnicos
* **Princípio Open/Closed:** Podemos adicionar novas armas (ex: `Laser`) sem nunca alterar a classe `Inimigo`.
* **Hot-Swapping:** As estratégias podem ser trocadas dinamicamente durante a execução.
