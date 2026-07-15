package VingadoresHeranca;

public class Main {
    
    public static void main(String[] args) {
        
        // Mais flexibilidade no código. Mais fácil de acessar os Vingadores
        // Antes só era possível criar uma lista de Homens de Ferro, uma de Homens Aranha e uma de Hulks, agora é possível criar uma lista de Vingadores
        Vingador tonyStark = new HomemDeFerro("Tony Stark", "Gênio, bilionário, playboy, filantropo", "Vingadores", "Mark 85", 100);

        HomemAranha peterParker = new HomemAranha("Peter Parker", "Agilidade e sentidos aguçados", "Vingadores", "Traje tecnológico", 50);

        Hulk bruceBanner = new Hulk("Bruce Banner", "Super força", "Vingadores", 50, true);

        tonyStark.salvarMundo();

        peterParker.salvarMundo();

        bruceBanner.salvarMundo();

        System.out.println("Teste toString - " + bruceBanner.toString());

        System.out.println(tonyStark.toString());
    }
}
