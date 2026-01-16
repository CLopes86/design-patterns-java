package strategy.ex02_strategy;

public class Main {
    public static void main(String[] args) {
        
        // RESPOSTA À PERGUNTA 3:
        // Criar um inimigo com: Linear, Direto e Bazuca.
        // Passamos as instâncias ("new") diretamente para o construtor.
        
        Inimigo soldadoMau = new Inimigo(new Linear(), new Direto(), new Bazuca());
        
        // Vamos testar para ver se funciona
        System.out.println("--- Teste do Inimigo ---");
        soldadoMau.mover();
        soldadoMau.apontar();
        soldadoMau.disparar();
    }
}
