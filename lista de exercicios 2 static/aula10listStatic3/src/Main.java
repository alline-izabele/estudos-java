public class Main {
    public static void main(String[] args) {
        RegistroAcademico r1 = new RegistroAcademico("Alline", 35, 12.5);
        RegistroAcademico r2 = new RegistroAcademico("Geovana", 81, 13.0);
        System.out.println(RegistroAcademico.getNumMatricula());
        System.out.println(r2.getNome());
    }
}