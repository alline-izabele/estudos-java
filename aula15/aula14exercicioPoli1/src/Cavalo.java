public class Cavalo extends Animal{
    public Cavalo(String nome, int idade){
        super(nome, idade);
    }
    public void corre(){
        System.out.println("cavalo correndo");
    }

    @Override
    public void emitirSom(){
        System.out.println("urri ri ri");
    }

    @Override
    public void mostrar(){
        System.out.println("É um cavalo");
        System.out.println("Nome: " + this.getNome());
    }
}
