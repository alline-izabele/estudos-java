public class Forma {
    protected String nome;
    protected final double pi = 3.14;

    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public double getPi(){
        return pi;
    }

    public double obterArea(){
        return 0;
    }

    public void exibirDados(){
        System.out.println("Forma: " + getNome());

        System.out.println("Area: ");
        obterArea();
    }
}
