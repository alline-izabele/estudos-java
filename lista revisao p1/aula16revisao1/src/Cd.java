public class Cd extends Produto{
    private int numFaixas;

    public Cd(int codigo, String nome, double preco, int numFaixas) {
        super(codigo, nome, preco);
        this.numFaixas = numFaixas;
    }

    public int getNumFaixas() {
        return numFaixas;
    }
    public void setNumFaixas(int numFaixas) {
        this.numFaixas = numFaixas;
    }

    public String toString(){
        super.toString();
        System.out.println("Num Faixas: " + numFaixas);
        return "";
    }
}
