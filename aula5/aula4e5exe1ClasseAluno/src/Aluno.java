public class Aluno {

    String nome;
    int ra;
    double altura;
    String corCabelo;
    double peso;
    int idade;
    char sexo;

    public void estudar(){
        System.out.println("Aluno estudando");
    }

    public void dormindo() {
        System.out.println("Aluno dormindo");
    }

    public void programando(){
        System.out.println("Aluno programando");
    }

    public void fazerAniversario(){
        System.out.println("Aluno fazendo aniversário! Parabéns! \nNova idade:"+ (idade+1));
    }
}
