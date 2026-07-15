package ControleAcesso;

public class CartaoAcesso implements Acesso{

    public CartaoAcesso(int idCartao, String nomeUsuario, int nivelAcesso){
        this.idCartao = idCartao;
        this.nomeUsuario = nomeUsuario;
        this.nivelAcesso = nivelAcesso;
        this.ativo = true;
    }

    private int idCartao;
    private String nomeUsuario;
    private int nivelAcesso;
    private boolean ativo;

    public int getIdCartao(){
        return idCartao;
    }

    public void setIdCartao(int idCartao){
        if(idCartao > 0){
            this.idCartao = idCartao;
        } else {
            System.err.println("Identificador inválido!");
        }
    }

    public String getNomeUsuario(){
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario){
        if(nomeUsuario != null && !nomeUsuario.isEmpty()){
            this.nomeUsuario = nomeUsuario;
        } else {
            System.err.println("Nome de Usuário inválido!");
        }
    }

    public int getNivelAcesso(){
        return nivelAcesso;
    }

    public void setNivelAcesso(int nivelAcesso){
        if(nivelAcesso > 0 && nivelAcesso < 6){
            this.nivelAcesso = nivelAcesso;
        } else {
            System.err.println("Nível de acesso inválido!");
        }
    }

    public boolean isAtivo(){
        return ativo;
    }

    public void desativarCartao(){
        if(this.ativo){
            this.ativo = false;
        } else {
            System.out.println("Cartão já desativado!");
        }
    }

    @Override
    public void permitirAcesso(){
        if(isAtivo() && nivelAcesso >= 3){
            System.out.println("Acesso concedido!");
        } else {
            System.out.println("Acesso negado!");
        }
    }
}