package CadastroUsuarios;

public class EmailNotificador implements Notificador{

    @Override
    public void enviarNotificacao(Usuario usuario){
        System.out.println("Enviando e-mail para " + usuario.getEmail() + "!");
    }

}
