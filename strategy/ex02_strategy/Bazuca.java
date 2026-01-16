package strategy.ex02_strategy;

public class Bazuca implements Arma {
    @Override
    public void disparar() {
        System.out.println("Arma: KABOOM! (Disparo de Bazuca)");
    }
}
