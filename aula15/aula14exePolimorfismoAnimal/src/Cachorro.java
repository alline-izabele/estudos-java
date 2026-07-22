public class Cachorro extends Animal{
    private String raca;

    public Cachorro(String nome, String raca) {
        super(nome);
        this.raca = raca;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    @Override
    public void mostrar(){
        System.out.println("é um cachorro");
    }

    public void morder(){
        System.out.println("cachorro mordendo");
    }
}
