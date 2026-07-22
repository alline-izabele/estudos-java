public class Disciplina {
    String nome;
    int qtdAlunos;
    String prof;
    int sala;
    String codigo;
    double cargaHoraria;

    public void encerrada(){
        System.out.println("Disciplina encerrada");
    }

    public void realocada(){
        System.out.println("Disciplina realocada");
    }

    public void mudancaProf(String newProf){
        prof = newProf;
    }

    public void aumentarCargaHoraria(){
        cargaHoraria = cargaHoraria + (cargaHoraria*0.2);

    }
}
