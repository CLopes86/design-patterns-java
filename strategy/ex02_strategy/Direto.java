package strategy.ex02_strategy;

public class Direto implements Pontaria {
    @Override
    public void apontar() {
        System.out.println("Pontaria: A apontar diretamente ao alvo.");
    }
}
