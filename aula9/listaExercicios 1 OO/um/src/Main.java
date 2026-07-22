public class Main {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario();
        Funcionario f2 = new Funcionario();
        Funcionario f3 = new Funcionario();

        System.out.println("Teste do construtor vazio:");
        System.out.println(f1.getNome());
        System.out.println(f1.getSobrenome());
        System.out.println(f1.getSalarioMensal());

        System.out.println("------------");
        System.out.println("Teste 1:\n");
        f2.setNome("Daniel");
        f2.setSobrenome("Amaral");
        f2.setSalarioMensal(1.250);
        System.out.println(f2.getNome());
        System.out.println(f2.getSobrenome());
        System.out.println(f2.getSalarioMensal());
        System.out.println("Salário anual: "+ f2.salarioAnual());
        System.out.println("Salario anual com aumento de 10%: "+ f2.aumentoDezAnual());

        System.out.println("------------");
        System.out.println("Teste 2:\n");
        f3.setNome("Alline");
        f3.setSobrenome("Izabele");
        f3.setSalarioMensal(1.500);

        System.out.println(f3.getNome());
        System.out.println(f3.getSobrenome());
        System.out.println(f3.getSalarioMensal());
        System.out.println("Salário anual: "+ f3.salarioAnual());
        System.out.println("Salario anual com aumento de 10%: "+ f3.aumentoDezAnual());


    }
}