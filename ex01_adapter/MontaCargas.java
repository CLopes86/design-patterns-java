package ex01_adapter;

public class MontaCargas {
    private int numAndares, ondeEsta = 0;

    public MontaCargas(int numAndares) {
        this.numAndares = numAndares;
    }

    // Nota: O nome é diferente de "sobe()"
    public void paraCima() {
        if (ondeEsta < numAndares)
            ondeEsta++;
    }

    // Nota: O nome é diferente de "desce()"
    public void paraBaixo() {
        if (ondeEsta > 0)
            ondeEsta--;
    }

    // Nota: O nome é diferente de "getAndarAtual()"
    public int getOndeEsta() {
        return ondeEsta;
    }
}