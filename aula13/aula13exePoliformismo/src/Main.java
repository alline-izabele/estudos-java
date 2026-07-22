public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Alline");
        p1.mostrar();

        Aluno a1 = new Aluno("Izabele", 123456);
        a1.mostrar();

        Pessoa p2 = new Aluno("Gladys", 456789);
        p2.mostrar();

        Aluno a2 = (Aluno) p2; //casting de Pessoa para Aluno
        a2.estudar();

        if(a2 instanceof Aluno){
            System.out.println("é instancia");
        }
        else{
            System.out.println("não é instancia");
        }
    }
}