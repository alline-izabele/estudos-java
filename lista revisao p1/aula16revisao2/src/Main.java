import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        double folhaTotal = 0;
        double folhaAssalariados = 0;
        int totalHoras = 0;

        Funcionario f1 = new Assalariado("Giseli", 2500);
        Funcionario f2 = new Assalariado("Ingrid", 3700);
        Funcionario f3 = new Assalariado("Jaqueline", 1950);
        Funcionario f4 = new Horista("Gustavo", 150, 20);
        Funcionario f5 = new Horista("Henrique", 100, 25);
        Funcionario f6 = new Horista("João", 170, 10);

        ArrayList<Funcionario> listaFunc = new ArrayList<>();

        listaFunc.add(f1);
        listaFunc.add(f2);
        listaFunc.add(f3);
        listaFunc.add(f4);
        listaFunc.add(f5);
        listaFunc.add(f6);

        for(Funcionario f:listaFunc){
            folhaTotal += f.recebePagamento();
            f.mostrarPagamento();

            if(f instanceof Assalariado){
                folhaAssalariados += f.recebePagamento();
            }
            else if(f instanceof Horista){
                totalHoras += ((Horista) f).getHorasTrabalhadas();
            }
        }
        System.out.println("Quantidade que a empresa deve pagar para todos os funcionarios: " + folhaTotal);
        System.out.println("Quantidade que a empresa deve pagar para os funcionarios assalariados (CLT): " + folhaAssalariados);
        System.out.println("Quantidade de horas trabalhadas pelos horistas: " + totalHoras);

    }
}