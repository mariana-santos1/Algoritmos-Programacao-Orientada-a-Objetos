package listadois;

public class Veiculo {
    
    private String marca;
    private String modelo;
    private int ano;
    private String cor;
    private double preco;
    //private boolean ligado;

    public Veiculo(String marca, String modelo, int ano, String cor, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.preco = preco;
        //this.ligado = false;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        if(marca != null && !marca.isEmpty()){
            this.marca = marca;
        } else {
            System.err.println("Marca inválida!");
        }
    }

    public String getModelo(){
        return modelo;
    }

    public void setModelo(String modelo){
        if(modelo != null && !modelo.isEmpty()){
            this.modelo = modelo;
        } else {
            System.err.println("Modelo inválido!");
        }
    }

    public int getAno(){
        return ano;
    }

    public void setAno(int ano){
        if(ano > 0){
            this.ano = ano;
        } else {
            System.err.println("Ano inválido!");
        }
    }

    public String getCor(){
        return cor;
    }

    public void setCor(String cor){
        if(cor != null && !cor.isEmpty()){
            this.cor = cor;
        } else {
            System.err.println("Cor inválida!");
        }
    }

    public double getPreco(){
        return preco;
    }

    public void setPreco(int preco){
        if(preco > 0){
            this.preco = preco;
        } else {
            System.err.println("Preco inválido!");
        }
    }

    // public boolean isLigado(){
    //     return ligado;
    // }

    // public void iniciar(){
    //     if(!ligado) {
    //         ligado = true;
    //         System.out.println("Carro ligado!");
    //     } else {
    //         System.out.println("Carro já ligado!");
    //     }
    // }

    public void iniciar(){
        System.out.println("Carro ligado!");
    }

    // public void parar(){
    //     if(ligado) {
    //         ligado = false;
    //         System.out.println("Carro parado!");
    //     } else {
    //         System.out.println("Carro já parado!");
    //     }
    // }

    public void parar(){
        System.out.println("Carro parado!");
    }
    
}
