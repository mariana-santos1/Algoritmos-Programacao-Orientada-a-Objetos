package listadois;

public class Estudante {

    private String nome;
    private String curso;
    private int idade;
    private String email;
    private String matricula;
    private boolean ativa;

    public Estudante(String nome, String curso, int idade, String email, String matricula) {
        this.nome = nome;
        this.curso = curso;
        this.idade = idade;
        this.email = email;
        this.matricula = matricula;
        this.ativa = false;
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

    public String getCurso(){
        return curso;
    }

    public void setCurso(String curso){
        if(curso != null && !curso.isEmpty()){
            this.curso = curso;
        } else {
            System.err.println("Curso inválido!");
        }
    }

    public int getIdade(){
        return idade;
    }

    public void setIdade(int idade){
        if(idade > 0){
            this.idade = idade;
        } else {
            System.err.println("idade inválida!");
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

    public String getMatricula(){
        return matricula;
    }

    public void setMatricula(String matricula){
        if(matricula != null && !matricula.isEmpty()){
            this.matricula = matricula;
        } else {
            System.err.println("Matricula inválida!");
        }
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void matricular(){
        if(!ativa){
            this.ativa = true;
            System.out.println("Estudante matriculado!");
        } else {
            System.err.println("Estudante já matriculado!");
        }
    }

    public void desmatricular() {
        if(ativa) {
            this.ativa = false;
            System.out.println("Estudante desmatriculado!");
        } else {
            System.out.println("Estudante já desmatriculado!");
        }
    }

    public void atualizarInformacoes(String atNome, String atCurso, int atIdade, String atEmail){
        this.nome = atNome;
        this.curso = atCurso;
        this.idade = atIdade;
        this.email = atEmail;
        System.out.println("Informações atualizadas!");
    }
}