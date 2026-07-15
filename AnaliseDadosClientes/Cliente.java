package AnaliseDadosClientes;

public abstract class Cliente {
    
    protected String nome;
    protected String email;
    protected int tempoRelacionamento;
    protected double pontuacaoBase;

    public Cliente(String nome, String email, int tempoRelacionamento, double pontuacaoBase) {
        this.nome = nome;
        this.email = email;
        this.tempoRelacionamento = tempoRelacionamento;
        this.pontuacaoBase = pontuacaoBase;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        if(email != null && !email.isEmpty()){
            this.email = email;
        } else {
            System.out.println("Email inválido!");
        }
    }

    public int getTempoRelacionamento() {
        return this.tempoRelacionamento;
    }

    public void setTempoRelacionamento(int tempoRelacionamento) {
        if(tempoRelacionamento >= 0){
            this.tempoRelacionamento = tempoRelacionamento;
        } else {
            System.out.println("Tempo de Relacionamento inválido!");
        }
    }

    public double getPontuacaoBase() {
        return this.pontuacaoBase;
    }

    public void setPontuacaoBase(double pontuacaoBase) {
        if(pontuacaoBase >= 0){
            this.pontuacaoBase = pontuacaoBase;
        } else {
            System.out.println("Pontuação Base inválida!");
        }
    }

    public abstract double calcularScoreFinal();

    public void exibirInformações(){
        System.out.println("Nome: " + this.nome + "\nEmail: " + this.email);
    }

    public void exibirInformações(boolean detalhesCompletos){
        exibirInformações();
        if(detalhesCompletos){
            System.out.println("Tempo de Relacionamento: " + this.tempoRelacionamento + "\nPontuação Base: " + this.pontuacaoBase);
        }
    }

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

    public void classificarCliente(){
        double score = calcularScoreFinal();
        if(score < 50.00){
            System.out.println("Baixo Valor!");
        } else if(score <= 100.00){
            System.out.println("Médio Valor!");
        } else {
            System.out.println("Alto Valor!");
        }
    }
    
}
