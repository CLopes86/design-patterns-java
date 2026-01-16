package strategy.ex01_strategy;

public class Soldado {
    private Arma arma;

    public Soldado(){
        this.arma = new Faca();
    }

    public void setArma(Arma novArma) {
        this.arma = novArma;
    }

    public void atacar(){
        System.out.println("O soldado vai atacar...");
        this.arma.usarArma();
    }
    
}
