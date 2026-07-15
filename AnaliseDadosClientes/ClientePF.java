package AnaliseDadosClientes;

public class ClientePF extends Cliente{
    
    private int idade;

    public ClientePF(String nome, String email, int tempoRelacionamento, double pontuacaoBase, int idade) {
        super(nome, email, tempoRelacionamento, pontuacaoBase);
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if(idade > 0){
            this.idade = idade;
        } else {
            System.out.println("Idade inválida!");
        }
    }

    @Override 
    public double calcularScoreFinal() {
        if(this.idade > 60){
            return (pontuacaoBase += pontuacaoBase*0.10);
        } else {
            return pontuacaoBase;
        }
    }

    @Override
    public void exibirInformações() {
        System.out.println("- Informações De Cliente PF -");
        super.exibirInformações();
        System.out.println("Idade: " + this.idade);
    }

    @Override
    public void exibirInformações(boolean detalhesCompletos){
        exibirInformações();
        if(detalhesCompletos){
            System.out.println("Tempo de Relacionamento: " + this.tempoRelacionamento + "\nPontuação Base: " + this.pontuacaoBase);
        }
    }

    @Override
    public void exibirInformações(boolean detalhesCompletos, boolean incluirScoreFinal){
        if(detalhesCompletos){
            exibirInformações(detalhesCompletos);
            if(incluirScoreFinal){
                System.out.println("Score Final: " + calcularScoreFinal());
            }
        } else {
            exibirInformações();
            if(incluirScoreFinal){
                System.out.println("Score Final: " + calcularScoreFinal());
            }
        }
    }

    
}
