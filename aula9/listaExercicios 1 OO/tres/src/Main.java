public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        Pessoa p2 = new Pessoa();
        Pessoa p3 = new Pessoa();
        Pessoa p4 = new Pessoa();

        p1.setNome("Albert Einstein");
        p1.setDia(14);
        p1.setMes(3);
        p1.setAno(1879);

        p2.setNome("Isaac Newton");
        p2.setDia(4);
        p2.setMes(1);
        p2.setAno(1643);

        System.out.println(p1.getNome()+", nascido em "+p1.getDia()+"/"+p1.getMes()+"/"+p1.getAno()+", teria "+p1.calculaIdade(12,3,2025)+" anos se estivesse vivo.");
        System.out.println(p2.getNome()+", nascido em "+p2.getDia()+"/"+p2.getMes()+"/"+p2.getAno()+", teria "+p2.calculaIdade(12,3,2025)+" anos se estivesse vivo.");
        p1.informaNome();
        p1.informaIdade();

        p2.informaNome();
        p2.informaIdade();

        System.out.println("____________________________________________");
        System.out.println("testando validação nos construtores");
        p3 = new Pessoa(51, 18, 999);
        System.out.println(p3.getDia());
    }
}