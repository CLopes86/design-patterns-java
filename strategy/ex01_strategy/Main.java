package strategy.ex01_strategy;

public class Main {
    public static void main(String[] args) {
        
      
        System.out.println("--- INÍCIO DO JOGO ---");
        Soldado rambo = new Soldado();
        
     
        rambo.atacar(); 
        
        
        System.out.println("\n--- ENCONTROU UMA ARMA NOVA ---");
        
      
        rambo.setArma(new Pistola());
        
     
        rambo.atacar();
    }
}
