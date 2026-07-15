package CadastroUsuarios;

public class WhatsappNotificador implements WhatsappNotificacao{
    
    private Usuario usuario;

    public WhatsappNotificador(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public boolean validarNumeroWhatsapp(String numero){
        return numero != null && !numero.isEmpty();
    }
    
    @Override
    public void enviarNotificacao(Usuario usuario) {
        if(validarNumeroWhatsapp(usuario.getTelefone())){
            System.out.println("Enviando mensagem via WhatsApp para " + usuario.getTelefone());
        } else {
            System.out.println("Mensagem não enviada! Número não validado!");
        }
    }
}
