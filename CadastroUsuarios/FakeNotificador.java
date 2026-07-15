package CadastroUsuarios;

public class FakeNotificador implements Notificador{
    
    public void enviarNotificacao(Usuario usuario){
        System.out.println("[FAKE] Notificação enviada para " + usuario.getNome());
    }

}
