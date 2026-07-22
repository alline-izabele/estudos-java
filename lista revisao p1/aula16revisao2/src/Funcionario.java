public class Funcionario {
    private String name;

    public Funcionario(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double recebePagamento(){
        return 0;
    }
    public void mostrarPagamento(){
        System.out.println("O pagamento do mês do funcionario " +getName()+ " é de: " + recebePagamento());
    }
}
