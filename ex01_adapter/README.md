# 🔌 Adapter Pattern: Elevador vs Monta-Cargas

## 📍 O Problema (Cenário)
Temos um sistema moderno de controlo de edifícios que espera interagir com objetos do tipo `Elevador` (Interface padrão).
No entanto, comprámos um **Monta-Cargas** antigo que tem o mesmo objetivo (levar coisas para cima e para baixo), mas a sua implementação (API) é incompatível:
*   `Elevador` espera `sobe()`, mas `MontaCargas` tem `paraCima()`.
*   `Elevador` espera `desce()`, mas `MontaCargas` tem `paraBaixo()`.

## ✅ A Solução (Adapter)
Criámos a classe `AdaptadorMontaCargas` que atua como um intermediário:
1.  **Implementa** a interface esperada (`Elevador`).
2.  **Recebe** o componente incompatível (`MontaCargas`) no construtor.
3.  **Traduz** as chamadas recebidas para o formato que o componente antigo entende.

## 📂 Estrutura
*   `Elevador.java`: Interface "Alvo" (Target).
*   `MontaCargas.java`: Classe "Adaptada" (Adaptee) - com interface incompatível.
*   `AdaptadorMontaCargas.java`: O Adaptador.
