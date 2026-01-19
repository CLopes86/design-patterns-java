package ex01_adapter;

public class AdaptadorMontaCargas implements Elevador {
    private MontaCargas mc;

    public AdaptadorMontaCargas(MontaCargas mc) {
        this.mc = mc;


    }

    @Override
    public void sobe() {
        System.out.println("Adaptador: Traduzindo 'sobe' para 'paraCima'...");
        mc.paraCima(); // Chamamos o método original do MontaCargas
    }

    @Override
    public void desce() {
        System.out.println("Adaptador: Traduzindo 'desce' para 'paraBaixo'...");
        mc.paraBaixo();
    }

    @Override
    public int getAndarAtual() {
        return mc.getOndeEsta(); // Tradução do getter
    }

	
}
