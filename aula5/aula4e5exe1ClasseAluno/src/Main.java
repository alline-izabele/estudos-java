public class Main {
    public static void main(String[] args) {
        Aluno al1 = new Aluno();
        al1.nome = "Alline";
        al1.ra = 230730;
        al1.corCabelo = "castanho";
        al1.altura = 1.60;
        al1.idade = 22;
        al1.peso = 85.0;
        al1.sexo = 'F';
        System.out.println(al1.nome);
        System.out.println(al1.ra);
        System.out.println(al1.corCabelo);
        System.out.println(al1.idade);
        System.out.println(al1.altura);
        System.out.println(al1.peso);
        System.out.println(al1.sexo);
        al1.estudar();

        System.out.println("\n|||||||||||||||||||||||||||||||||||\n");
        Aluno al2 = new Aluno();
        al2.nome = "Daniel";
        al2.ra = 192508;
        al2.corCabelo = "loiro";
        al2.altura = 1.82;
        al2.idade = 25;
        al2.peso = 58.0;
        al2.sexo = 'M';
        System.out.println(al2.nome);
        System.out.println(al2.ra);
        System.out.println(al2.corCabelo);
        System.out.println(al2.idade);
        System.out.println(al2.altura);
        System.out.println(al2.peso);
        System.out.println(al2.sexo);
        al2.dormindo();

        System.out.println("\n|||||||||||||||||||||||||||||||||||\n");
        Aluno al3 = new Aluno();
        al3.nome = "Beatriz";
        al3.ra = 256402;
        al3.corCabelo = "ruivo";
        al3.altura = 1.73;
        al3.idade = 21;
        al3.peso = 74.0;
        al3.sexo = 'F';
        System.out.println(al3.nome);
        System.out.println(al3.ra);
        System.out.println(al3.corCabelo);
        System.out.println(al3.idade);
        System.out.println(al3.altura);
        System.out.println(al3.peso);
        System.out.println(al3.sexo);
        al3.programando();
        al3.fazerAniversario();

        System.out.println("\n-------------------------------------------------------\n");

        Disciplina d1 = new Disciplina();
        d1.nome = "Programação WEB";
        d1.prof = "Simone";
        d1.qtdAlunos = 30;
        d1.sala = 05;
        d1.codigo = "WEB1";
        d1.cargaHoraria = 100;
        System.out.println(d1.nome);
        System.out.println("Professor(a): "+d1.prof);
        System.out.println("Quantidade de alunos da sala: "+d1.qtdAlunos);
        System.out.println("Sala: "+d1.sala);
        System.out.println("Código: "+d1.codigo);
        System.out.printf("Carga horária: %.0f\n", d1.cargaHoraria);
        d1.encerrada();

        System.out.println("\n|||||||||||||||||||||||||||||||||||\n");
        Disciplina d2 = new Disciplina();
        d2.nome = "Programação Desktop";
        d2.prof = "Tania";
        d2.qtdAlunos = 25;
        d2.sala = 07;
        d2.codigo = "DESKTOP1";
        d2.cargaHoraria = 200;
        System.out.println(d2.nome);
        System.out.println("Professor(a): "+d2.prof);
        System.out.println("Quantidade de alunos da sala: "+d2.qtdAlunos);
        System.out.println("Sala: "+d2.sala);
        System.out.println("Código: "+d2.codigo);
        System.out.printf("Carga horária: %.0f\n", d2.cargaHoraria);
        d2.realocada();
        d2.aumentarCargaHoraria();
        System.out.printf("Carga horária aumentada.\nNova carga: %.0f", d2.cargaHoraria);

        System.out.println("\n|||||||||||||||||||||||||||||||||||\n");

        Disciplina d3 = new Disciplina();
        d3.nome = "Programação Mobile";
        d3.prof = "Guilherme";
        d3.qtdAlunos = 35;
        d3.sala = 9;
        d3.codigo = "MOBILE1";
        d3.cargaHoraria = 50;
        System.out.println(d3.nome);
        System.out.println("Professor(a): "+d3.prof);
        System.out.println("Quantidade de alunos da sala: "+d3.qtdAlunos);
        System.out.println("Sala: "+d3.sala);
        System.out.println("Código: "+d3.codigo);
        System.out.printf("Carga horária: %.0f\n", d3.cargaHoraria);
        d3.mudancaProf("Danilo");
        System.out.println("Professor(a): "+d3.prof);

        System.out.println("\n-------------------------------------------------------\n");

        Caderno c1 = new Caderno();
        c1.paginas = 80;
        c1.preco = 11.90;
        c1.peso = 180;
        c1.cor = "Roxo";
        c1.marca = "Tilibra";
        c1.pautada = true;
        System.out.println("O caderno possui: "+c1.paginas);
        System.out.printf("Preço: %f", c1.preco);
        System.out.println("Peso: "+c1.peso+"g");
        System.out.println("Cor da capa: "+c1.cor);
        System.out.println("Marca: "+c1.marca);
        c1.rasgado();

        Caderno c2 = new Caderno();
        c2.paginas = 80;
        c2.preco = 11.90;
        c2.peso = 180;
        c2.cor = "Roxo";
        c2.marca = "Tilibra";
        c2.pautada = true;
        System.out.println("O caderno possui: "+c2.paginas);
        System.out.printf("Preço: %f", c2.preco);
        System.out.println("Peso: "+c2.peso+"g");
        System.out.println("Cor da capa: "+c2.cor);
        System.out.println("Marca: "+c2.marca);
        c2.todoUsado();

        Caderno c3 = new Caderno();
        c3.paginas = 80;
        c3.preco = 11.90;
        c3.peso = 180;
        c3.cor = "Roxo";
        c3.marca = "Tilibra";
        c3.pautada = false;
        System.out.println("O caderno possui: "+c3.paginas);
        System.out.printf("Preço: %f", c3.preco);
        System.out.println("Peso: "+c3.peso+"g");
        System.out.println("Cor da capa: "+c3.cor);
        System.out.println("Marca: "+c3.marca);
        c3.trocar();
    }
}