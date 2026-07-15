package Ong;

import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Main {
    
    public Date dataAtual = new Date();

    public Date getDataAtual(){
        return dataAtual;
    }


    public static void main(String[] args) {


        Violacao ViolacaoUm = new Violacao(0, null, null);
        System.out.println(ViolacaoUm.getDataViolacao());
    }
}
