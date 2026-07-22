public class Cliente extends Pessoa implements IPessoa{

    public Cliente(){}
    public Cliente(String nome, int idade, char fouM, String cpf) {
        super(nome, idade, fouM, cpf);
    }

    @Override
    public void exibir(){
        System.out.println("Nome:\n"+getNome());
        System.out.println("CPF:\n"+getCpf());
        System.out.println("Sexo (F/M):\n"+getFouM());
        System.out.println("Idade:\n"+getIdade());
        System.out.println("Quantidade de itens comprados:\n"+getQtdItensComprados());
    }

    @Override
    public void atualizarDados(String nome, int idade) {

    }
}
