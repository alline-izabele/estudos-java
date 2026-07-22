public class Cachorro extends Animal{

    public Cachorro(String nome, int idade){
        super(nome, idade);
    }

    public void corre(){
        System.out.println("cachorro correndo");
    }

    @Override
    public void emitirSom(){
        System.out.println("au au");
    }
}
