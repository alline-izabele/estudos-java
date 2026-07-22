public class Main {
    public static void main(String[] args) {
        Aluno al1 = new Aluno();
        al1.setNome("Alline");
        al1.setRA(230730);
        al1.setCorCabelo("castanho");
        al1.setAltura(1.60);
        al1.setIdade(22);
        al1.setPeso(85.0);
        al1.setSexo('F');
        System.out.println(al1.getNome());
        System.out.println(al1.getRA());
        System.out.println(al1.getCorCabelo());
        System.out.println(al1.getIdade());
        System.out.println(al1.getAltura());
        System.out.println(al1.getPeso());
        System.out.println(al1.getSexo());
        al1.estudar();

        System.out.println("\n|||||||||||||||||||||||||||||||||||\n");
        Aluno al2 = new Aluno();
        al2.setNome("Daniel");
        al2.setRA(192508);
        al2.setCorCabelo("loiro");
        al2.setAltura(1.82);
        al2.setIdade(25);
        al2.setPeso(58.0);
        al2.setSexo('M');
        System.out.println(al2.getNome());
        System.out.println(al2.getRA());
        System.out.println(al2.getCorCabelo());
        System.out.println(al2.getIdade());
        System.out.println(al2.getAltura());
        System.out.println(al2.getPeso());
        System.out.println(al2.getSexo());
        al2.dormindo();

        System.out.println("\n|||||||||||||||||||||||||||||||||||\n");
        Aluno al3 = new Aluno();
        al3.setNome("Beatriz");
        al3.setRA(256402);
        al3.setCorCabelo("ruivo");
        al3.setAltura(1.73);
        al3.setIdade(21);
        al3.setPeso(74.0);
        al3.setSexo('F');
        System.out.println(al3.getNome());
        System.out.println(al3.getRA());
        System.out.println(al3.getCorCabelo());
        System.out.println(al3.getIdade());
        System.out.println(al3.getAltura());
        System.out.println(al3.getPeso());
        System.out.println(al3.getSexo());
        al3.programando();
        al3.fazerAniversario();

        System.out.println("\n-------------------------------------------------------\n");

    }
}