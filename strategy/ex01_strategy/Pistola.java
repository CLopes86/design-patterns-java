package strategy.ex01_strategy;

public class Pistola implements Arma {

    @Override
    public void usarArma() {
        System.out.println("Disparar pistola! (Bang Bang)");
    }
    
}
