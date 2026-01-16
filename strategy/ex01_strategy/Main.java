package strategy.ex01_strategy;

public class Main {
    public static void main(String[] args) {
        
        // 1. Criar o nosso soldado (o Rambo)
        System.out.println("--- INÍCIO DO JOGO ---");
        Soldado rambo = new Soldado();
        
        // 2. Ele ataca com a arma padrão (definida no construtor)
        rambo.atacar(); 
        
        // 3. O jogo avança e ele encontra uma Pistola no chão!
        System.out.println("\n--- ENCONTROU UMA ARMA NOVA ---");
        
        // AQUI ESTÁ A MAGIA: Trocamos o comportamento sem criar um novo soldado!
        rambo.setArma(new Pistola());
        
        // 4. Agora ele ataca de forma diferente
        rambo.atacar();
    }
}
