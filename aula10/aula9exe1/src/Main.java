public class Main {
    public static void main(String[] args) {
        String palavra = "Viparalelepipedo";
        String palavra2 = "Paralelepipedosa";
        char posicao2;
        String palavraMaiuscula;

        palavraMaiuscula = palavra.toUpperCase();

        System.out.println("A palavra é:");
        System.out.println(palavra);

        posicao2 = palavra.charAt(2);
        System.out.println("Caractere na posição 2: "+posicao2);
        System.out.println(palavraMaiuscula);
        System.out.println("Palavra termina com sa?");
        System.out.println(palavra.endsWith("sa"));
        System.out.println("Palavra começa com Vi?");
        System.out.println(palavra.startsWith("Vi"));

        System.out.println(palavra+" é igual a "+palavra2+"?");
        if(palavra.equals(palavra2)){
            System.out.println("Elas são iguaiss! eba");
        }
        else{
            System.out.println("Elas não são iguais :(");
        }
    }
}