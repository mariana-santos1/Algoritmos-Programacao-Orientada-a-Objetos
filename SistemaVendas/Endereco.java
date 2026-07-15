public class Endereco {
    
    private final int id;
    private String nomeRua;
    private String numero;
    private String complemento;
    private String cep;
    private String cidade;
    private String estado;
    
    public Endereco(int id, String nomeRua, String numero, String complemento, String cep, String cidade, String estado) {
        this.id = id;
        this.nomeRua = nomeRua;
        this.numero = numero;
        this.complemento = complemento;
        this.cep = cep;
        this.cidade = cidade;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public String getNomeRua() {
        return nomeRua;
    }

    public void setNomeRua(String nomeRua) {
        if(nomeRua != null && !nomeRua.isEmpty()){
            this.nomeRua = nomeRua;
        } else {
            System.err.println("Nome da rua inválido!");
        }
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        if(numero != null && !numero.isEmpty()){
            this.numero = numero;
        } else {
            System.err.println("Número inválido!");
        }
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        if(complemento != null && !complemento.isEmpty()){
            this.complemento = complemento;
        } else {
            System.err.println("Complemento inválido!");
        }
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        if(cep != null && !cep.isEmpty()){
            this.cep = cep;
        } else {
            System.err.println("CEP inválido!");
        }
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        if(cidade != null && !cidade.isEmpty()){
            this.cidade = cidade;
        } else {
            System.err.println("Cidade inválida!");
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(estado != null && !estado.isEmpty()){
            this.estado = estado;
        } else {
            System.err.println("Estado inválido!");
        }
    }
}
