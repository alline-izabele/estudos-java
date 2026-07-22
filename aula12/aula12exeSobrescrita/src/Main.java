public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Zé", 23);
        p1.mostrar();

        System.out.println();
        Aluno al1 = new Aluno("Jão", 11, 123456);
        al1.mostrar();

        System.out.println();
        Bolsista b1 = new Bolsista("Biel", 25, 987654, 1000);
        b1.mostrar();
    }
}