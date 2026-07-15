package CadastroUsuarios;

public class Main {
    
    public static void main(String[] args) {
        
        Usuario usuarioUm = new Usuario("Maria Silva", "mariasilva@gmai.com", "9 9999-9999");

        EmailNotificador email = new EmailNotificador();
        SmsNotificador sms = new SmsNotificador();
        FakeNotificador fake = new FakeNotificador();

        RepositorioDeUsuarios repositorio = new RepositorioDeUsuarios();
        repositorio.salvar(usuarioUm);
        
        //ServicoDeCadastroDeUsuario servico = new ServicoDeCadastroDeUsuario(repositorio, email);
        ServicoDeCadastroDeUsuario servico = new ServicoDeCadastroDeUsuario(repositorio, sms);
        servico.registrarUsuario(usuarioUm);
      
        WhatsappNotificador wpp = new WhatsappNotificador(usuarioUm);
        System.out.println(wpp.validarNumeroWhatsapp(usuarioUm.getTelefone()));
        wpp.enviarNotificacao(usuarioUm);
    }
}