package strategy.ex02_strategy;

public class Linear implements Movimento {
    @Override
    public void mover() {
        System.out.println("Movimento: A andar em linha reta.");
    }
}
