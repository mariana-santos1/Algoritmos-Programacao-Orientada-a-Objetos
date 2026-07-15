package Ong;

import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Violacao {

    public Violacao(int gravidade, String tipo, Date dataViolacao){
        this.gravidade = gravidade;
        this.tipo = tipo;
        this.dataViolacao = dataViolacao;
    }

    private int gravidade;
    private String tipo;
    private Date dataViolacao;
    private Date dataAtual = new Date();

    public int getGravidade(){
        return gravidade;
    }

    public void setGravidade(int gravidade){
        if(gravidade > 0 && gravidade < 6){
            this.gravidade = gravidade;
        } else {
            System.err.println("Valor enválido!");
        }
    }

    public String getTipo(){
        return tipo;
    }

    public void setTipo(String tipo){
        if(tipo != null && !tipo.isEmpty()){
            this.tipo = tipo;
        } else {
            System.err.println("Tipo enválido!");
        }
    }

    public Date getDataViolacao(){
        return dataViolacao;
    }

    public void setDataViolacao(Date dataViolacao){
        if(dataViolacao.before(dataAtual) || dataViolacao.equals(dataAtual)){
            this.dataViolacao = dataViolacao;
        } else {
            System.err.println("Data inválida!");
        }
    }


}
