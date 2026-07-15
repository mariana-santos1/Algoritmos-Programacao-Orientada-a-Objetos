package CadastroUsuarios;

public class SmsNotificador implements Notificador{

    @Override
    public void enviarNotificacao(Usuario usuario){
        System.out.println("Enviando SMS para " + usuario.getTelefone() + "!");
    }
}
