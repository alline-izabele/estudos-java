public class Main {
    public static void main(String[] args) {
        Funcionario fun1 = new Funcionario("Alexandra", 6547);
        Gerente g1 = new Gerente("Alline", 1234, "alline12", "abc123");

        Telefonistas t1 = new Telefonistas("Raquel", 1022, "r659");
        Secretarios sec1 = new Secretarios("Henrique", 900, 948);

        System.out.println("---------------------------------------------------------------------");
        System.out.println("Informações dos funcionarios: ");
        System.out.println();
        System.out.println("Funcionario: "+ fun1.getNome()+ ", salario: " + fun1.getSalario());
        System.out.println("Gerente: "+ g1.getNome()+ ", salario: " + g1.getSalario() + ", user: " + g1.getUser() + ", password: " + g1.getPwrd());
        System.out.println("Telefonistas: "+ t1.getNome()+ ", salario: " + t1.getSalario() + ", codigo de estação: " + t1.getCodEst());
        System.out.println("Secretarios: "+ sec1.getNome()+ ", salario: " + sec1.getSalario() + ", ramal: " + sec1.getRamal());

        System.out.println("---------------------------------------------------------------------");
        System.out.println("Bonificações totais:");
        System.out.println("Bonificação total de "+ fun1.getNome() +": "+ fun1.calcBonificacao());
        System.out.println("Nova bonificação de gerente: "+ g1.calcBonificacao());
        System.out.println("Bonificação total de "+ t1.getNome() +": "+ t1.calcBonificacao());
        System.out.println("Bonificação total de "+ sec1.getNome() +": "+ sec1.calcBonificacao());

        System.out.println("---------------------------------------------------------------------");
        System.out.println("Função mostraDados(): ");
        fun1.mostraDados();
        System.out.println();
        g1.mostraDados();
        System.out.println();
        t1.mostraDados();
        System.out.println();
        sec1.mostraDados();
        System.out.println();



    }
}