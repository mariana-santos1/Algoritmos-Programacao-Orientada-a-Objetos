package CadastroUsuarios;

public class Usuario {
    
    private String nome;
    private String email;
    private String telefone;
    
    public Usuario(String nome, String email, String telefone) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    public String getNome() {
        return this.nome;
    }
    //tirar sets
    public void setNome(String nome) {
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            System.err.println("Nome inválido!");
        }
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        if(email != null && !email.isEmpty()){
            this.email = email;
        } else {
            System.err.println("Email inválido!");
        }
    }

    public String getTelefone() {
        return this.telefone;
    }

    public void setTelefone(String telefone) {
        if(telefone != null && !telefone.isEmpty()){
            this.telefone = telefone;
        } else {
            System.err.println("Telefone inválido!");
        }
    }

    @Override
    public String toString() {
        return "Usuario [Nome: " + nome + ", Email: " + email + ", Telefone: " + telefone + "]";
    }
    
}
