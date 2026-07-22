public class Disciplina {
    String diaSemana;
    String nome;
    int qtdAlunos;
    String prof;
    int sala;
    int horario;

    public void encerrada(){
        System.out.println("Disciplina encerrada");
    }

    public void realocada(){
        System.out.println("Disciplina realocada");
    }

    public void mudancaProf(String newProf){
        prof = newProf;
    }
}
