public class Gato extends Animal{

    private boolean arranha;

    public Gato(String nome, boolean arranha) {
        super(nome);
        this.arranha = arranha;
    }

    public void setArranha(boolean arranha) {
        this.arranha = arranha;
    }

    public boolean isArranha(){
        return arranha;
    }

    @Override
    public void mostrar(){
        System.out.println("é um gato");
    }

    public void miar(){
        System.out.println("gato miando");
    }
}
