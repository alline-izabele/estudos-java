public class Main {
    public static void main(String[] args) {
        String frase = "eu amo a aula da tania";

        try {
            System.out.println(frase.toUpperCase());
            System.out.println(frase.charAt(5));
        }
        catch (Exception e) {
            System.out.println("A frase não pode ser nula");
        }
        Aluno al = new Aluno();

        try {
            al.setRa(-1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }


        System.out.println("Continuando o programa");
        System.out.println("Fim do programa");
    }
}