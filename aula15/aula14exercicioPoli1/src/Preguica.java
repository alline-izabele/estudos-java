public class Preguica extends Animal{

    public Preguica(String nome, int idade){
        super(nome, idade);
    }

    public void sobeArvore(){
        System.out.println("preguiça subindo arvore");
    }

    @Override
    public void emitirSom(){
        System.out.println("zZzZzZzZzZ");
    }

    @Override
    public void mostrar(){
        System.out.println("É uma preguiça");
        System.out.println("Nome: " + this.getNome());
    }
}
