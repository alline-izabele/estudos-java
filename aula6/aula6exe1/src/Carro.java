public class Carro {
    //atributos
    private String placa;
    private String cor;
    private String marca;
    private String modelo;
    private int km;
    private double preco;

    public String getPlaca() {
        return this.placa;
    }
    public void setPlaca(String placa){
        this.placa = placa;
    }

    public String getCor() {
        return this.cor;
    }
    public void setCor(String cor){
        this.cor = cor;
    }

    public String getMarca() {
        return this.marca;
    }
    public void setMarca(String marca){
        this.marca = marca;
    }

    public String getModelo() {
        return this.modelo;
    }
    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public int getKM() {
        return this.km;
    }
    public void setKM(int km){
        this.modelo = modelo;
    }

    public double getPreco() {
        return this.preco;
    }
    public void setPreco(double preco){
        if(preco<0){
            System.out.println("Erro");
        }
        else {
            this.preco = preco;
        }
    }

    //metodos
    public void ligar(){
        System.out.println("Ligando carro");
    }

    public double aumentarPreco(){
        return preco*1.15;
    }

    public void pintar(String novaCor){
        cor = novaCor;
    }
}