package RelacionamentoEntreClasses;

public class main {

    public static void main(String[] args) {

        Endereco enderecoUm = new Endereco();
        enderecoUm.setCidade("Iguatu");
        enderecoUm.setNomeRua("Rua ABC");
        System.out.println("Cidade: " + enderecoUm.getCidade());

        Telefone telefoneUm = new Telefone();
        telefoneUm.setTipo("Celular");
        telefoneUm.setDdd("88");
        telefoneUm.setNumero("99608-8474");

        Telefone telefoneDois = new Telefone();
        telefoneDois.setTipo("Celular");
        telefoneDois.setDdd("88");
        telefoneDois.setNumero("99876-0123");

        Telefone telefoneTres = new Telefone();
        telefoneTres.setTipo("Celular");
        telefoneTres.setDdd("88");
        telefoneTres.setNumero("90123-4567");

        Telefone[] telefones = {telefoneUm, telefoneDois, telefoneTres};

        Contato contato1 = new Contato();
        contato1.setNome("Karlos");
        contato1.setEndereco(enderecoUm);
        contato1.setTelefones(telefones);
        System.out.println(contato1.getEndereco().getCidade());

        contato1.imprimirContatos();

        //Contato contato2 = new Contato();
        //contato2.setNome("Maria");
        //contato2.setEndereco(enderecoUm);
        //contato2.setTelefone(telefoneDois);

    }

}
