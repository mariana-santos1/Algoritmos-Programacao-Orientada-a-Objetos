package listadois;

public class Cliente {
     
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String endereco;

    public Cliente(String nome, String cpf, String email, String telefone, String endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            System.err.println("Nome inválido!");
        }
    }

    public String getCpf(){
        return cpf;
    }

    public void setCpf(String cpf){
        if(cpf != null && !cpf.isEmpty()){
            this.cpf = cpf;
        } else {
            System.err.println("CPF inválido!");
        }
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        if(email != null && !email.isEmpty()){
            this.email = email;
        } else {
            System.err.println("Email inválido!");
        }
    }

    public String getTelefone(){
        return telefone;
    }

    public void setTelefone(String telefone){
        if(telefone != null && !telefone.isEmpty()){
            this.telefone = telefone;
        } else {
            System.err.println("Telefone inválido!");
        }
    }

    public String getEndeco(){
        return endereco;
    }

    public void setEndereco(String endereco){
        if(endereco != null && !endereco.isEmpty()){
            this.endereco = endereco;
        } else {
            System.err.println("Endereco inválido!");
        }
    }

    public void exibirInformacoes() {
        if(nome != null && !nome.isEmpty()){
            System.out.println("Nome: " + nome);
            System.out.println("CPF: " + cpf);
            System.out.println("Email: " + email);
            System.out.println("Telefone: " + telefone);
            System.out.println("Endereco: " + endereco);
        } else {
            System.err.println("Cliente não encontrado!");
        }
    }
}
