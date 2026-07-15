package CadastroUsuarios;

public class ServicoDeCadastroDeUsuario {
    
    private RepositorioDeUsuarios repo;
    private Notificador notificador;

    public ServicoDeCadastroDeUsuario(RepositorioDeUsuarios repo, Notificador notificador) {
        this.repo = repo;
        this.notificador = notificador;
    }

    public RepositorioDeUsuarios getRepo() {
        return this.repo;
    }

    public Notificador getNotificador() {
        return this.notificador;
    }

    public void registrarUsuario(Usuario usuario){
        notificador.enviarNotificacao(usuario);
    }
    
}
