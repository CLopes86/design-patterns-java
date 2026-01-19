package ex01_adapter;

public class Main {
    public static void main(String[] args) {
        MontaCargas cargaPesada = new MontaCargas(30);
        Elevador elevadorAdaptado = new AdaptadorMontaCargas(cargaPesada);

        // 3. Usar no Sistema
        // O sistema trata-o como um Elevador normal!
        System.out.println("--- Teste do Adaptador ---");
        
        elevadorAdaptado.sobe();  // O código do adaptador chama o paraCima()
        elevadorAdaptado.sobe();
        
        System.out.println("Andar atual: " + elevadorAdaptado.getAndarAtual());
        
        elevadorAdaptado.desce(); // O código do adaptador chama o paraBaixo()
        
        System.out.println("Andar atual: " + elevadorAdaptado.getAndarAtual());

    }


    
}
