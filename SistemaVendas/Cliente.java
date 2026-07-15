public class Cliente {
    
    private final int id;
    private String nome;
    private int idade;
    private String email;
    private int qtdEnderecos;
    private int qtdPedidos;
    private Endereco[] enderecos;
    private Pedido[] pedidos;
    

    public Cliente(int id, String nome, int idade, String email) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.qtdPedidos = 0;
        this.qtdEnderecos = 0;
        this.enderecos = new Endereco[2];
        this.pedidos = new Pedido[10];
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            System.err.println("Nome inválido!");
        }
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if(idade > 0){
            this.idade = idade;
        } else {
            System.err.println("Idade inválida!");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email != null && !email.isEmpty()){
            this.email = email;
        } else {
            System.err.println("Email inválido!");
        }
    }

    public Endereco[] getEnderecos() {
        Endereco[] lista = new Endereco[qtdEnderecos];
        for(int i = 0; i < qtdEnderecos; i++){
            lista[i] = enderecos[i];
        }
        return lista;
    }
    
    public void adicionarEndereco(Endereco endereco) {
        if(endereco != null){
            if(qtdEnderecos == enderecos.length){
                Endereco[] novoArray = new Endereco[enderecos.length * 2];
                for(int i = 0; i < enderecos.length; i++){
                    novoArray[i] = enderecos[i];
                }
                enderecos = novoArray;
            }
            enderecos[qtdEnderecos] = endereco;
            qtdEnderecos++;
        } else {
            System.err.println("Endereço inválido!");
        }
    }

    public Pedido[] getPedidos() {
        Pedido[] listaPedidos = new Pedido[qtdPedidos];
        for(int i = 0; i < qtdPedidos; i++){
            listaPedidos[i] = pedidos[i];
        }
        return listaPedidos;
    }

    public void adicionarPedido(Pedido pedido) {
        if(pedido != null){
            if(qtdPedidos == pedidos.length){
                Pedido[] novoArrayPedidos = new Pedido[pedidos.length * 2];
                for(int i = 0; i < pedidos.length; i++){
                    novoArrayPedidos[i] = pedidos[i];
                }
                pedidos = novoArrayPedidos;
            }
            pedidos[qtdPedidos] = pedido;
            qtdPedidos++;
        } else {
            System.err.println("Pedido inválido!");
        }
    }
}
