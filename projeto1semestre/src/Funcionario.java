public class Funcionario extends Pessoa implements IPessoa{
        private String setor;
        private String cpf;
        private double salario;

        public Funcionario(){};

        public Funcionario(String nome, int idade, char FouM, String setor, String cpf, double salario) {
            super(nome, idade, FouM, cpf);
            this.setor = setor;
            this.cpf = cpf;
            this.salario = salario;
        }

        public String getSetor() {
            return setor;
        }

        public void setSetor(String setor) {
            this.setor = setor;
        }

        public String getCpf() {
            return cpf;
        }

        public void setCpf(String cpf) {
            this.cpf = cpf;
        }

        public double getSalario() {
            return salario;
        }

        public void setSalario(double salario) {
            this.salario = salario;
        }

        @Override
        public void exibir() {
            System.out.println("Nome: " +getNome());
            System.out.println("Idade: " +getIdade());
            System.out.println("Setor: " +getSetor());
            System.out.println("CPF: " +getCpf());
            System.out.println("Salario: " +getSalario());
        }

        @Override
        public void atualizarDados(String nome, int idade) {
            setNome(nome);
            setIdade(idade);
        }
}
