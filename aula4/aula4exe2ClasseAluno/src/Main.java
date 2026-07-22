public class Main {
    public static void main(String[] args) {
        Aluno al1 = new Aluno();
        al1.nome = "Alline";
        al1.corCabelo = "castanho";
        al1.altura = 1.60;
        al1.idade = 22;
        al1.peso = 85.0;
        al1.sexo = 'F';
        System.out.println(al1.nome);
        System.out.println(al1.idade);
        System.out.println(al1.altura);
        al1.estudar();

        Aluno al2 = new Aluno();
        al1.nome = "Daniel";
        al1.corCabelo = "loiro";
        al1.altura = 1.82;
        al1.idade = 25;
        al1.peso = 58.0;
        al1.sexo = 'M';
        System.out.println(al2.nome);
        System.out.println(al2.idade);
        System.out.println(al2.altura);
        al2.dormindo();

        Aluno al3 = new Aluno();
        al1.nome = "Beatriz";
        al1.corCabelo = "ruivo";
        al1.altura = 1.73;
        al1.idade = 21;
        al1.peso = 74.0;
        al1.sexo = 'F';
        System.out.println(al3.nome);
        System.out.println(al3.idade);
        System.out.println(al3.altura);
        al3.programando();


        Disciplina d1 = new Disciplina();
        d1.nome = "Programação WEB";
        d1.prof = "Simone";
        d1.qtdAlunos = 30;
        d1.sala = 05;
        System.out.println(d1.nome);
        System.out.println(d1.prof);
        System.out.println(d1.qtdAlunos);
        d1.encerrada();

        Disciplina d2 = new Disciplina();
        d2.nome = "Programação Desktop";
        d2.prof = "Tania";
        d2.qtdAlunos = 25;
        d2.sala = 07;
        System.out.println(d2.nome);
        System.out.println(d2.prof);
        System.out.println(d2.qtdAlunos);
        d2.realocada();

        Disciplina d3 = new Disciplina();
        d3.nome = "Programação Mobile";
        d3.prof = "Guilherme";
        d3.qtdAlunos = 35;
        d3.sala = 9;
        System.out.println(d3.nome);
        System.out.println(d3.prof);
        System.out.println(d3.qtdAlunos);
        d3.mudancaProf("Danilo");
        System.out.println(d3.prof);
    }
}