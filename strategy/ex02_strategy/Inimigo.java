package strategy.ex02_strategy;

public class Inimigo {
    // 1. COMPOSIÇÃO: O Inimigo TEM estas capacidades
    private Movimento movimento;
    private Pontaria pontaria;
    private Arma arma;

    // 2. CONSTRUTOR: Recebe as "peças" de fora (Injeção de Dependência)
    // É assim que "montamos" o inimigo, como se fosse LEGO.
    public Inimigo(Movimento m, Pontaria p, Arma a) {
        this.movimento = m;
        this.pontaria = p;
        this.arma = a;
    }

    // 3. MÉTODOS: O Inimigo delega a ação para a peça que tem
    public void mover() {
        this.movimento.mover();
    }

    public void apontar() {
        this.pontaria.apontar();
    }

    public void disparar() {
        this.arma.disparar();
    }
}
