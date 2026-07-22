public class RegistroAcademico {
    private String nome;
    private static int numMatricula;
    private int codCurso;
    private double percCobranca;

    public RegistroAcademico(String nome, int codCurso, double percCobranca) {
        this.nome = nome;
        this.codCurso = codCurso;
        this.percCobranca = percCobranca;
        numMatricula += 1;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public static int getNumMatricula() {
        return numMatricula;
    }

    public static void setNumMatricula(int numMatricula) {
        RegistroAcademico.numMatricula = numMatricula;
    }

    public int getCodCurso() {
        return codCurso;
    }

    public void setCodCurso(int codCurso) {
        this.codCurso = codCurso;
    }

    public double getPercCobranca() {
        return percCobranca;
    }

    public void setPercCobranca(int percCobranca) {
        this.percCobranca = percCobranca;
    }
}
