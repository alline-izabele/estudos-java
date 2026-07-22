public class Aluno {

    private String nome;
    private int ra;
    private double altura;
    private String corCabelo;
    private double peso;
    private int idade;
    private char sexo;

    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public int getRA(){
        return this.ra;
    }
    public void setRA(int ra){
        this.ra = ra;
    }

    public double getAltura(){
        return this.altura;
    }
    public void setAltura(double altura){
        this.altura = altura;
    }

    public String getCorCabelo(){
        return this.corCabelo;
    }
    public void setCorCabelo(String corCabelo){
        this.corCabelo = corCabelo;
    }

    public double getPeso(){
        return this.peso;
    }
    public void setPeso(double peso){
        this.peso = peso;
    }

    public int getIdade(){
        return this.idade;
    }
    public void setIdade(int idade){
        this.idade = idade;
    }

    public int getSexo(){
        return this.sexo;
    }
    public void setSexo(char sexo){
        this.sexo = sexo;
    }

    public void estudar(){
        System.out.println("Aluno estudando");
    }

    public void dormindo() {
        System.out.println("Aluno dormindo");
    }

    public void programando(){
        System.out.println("Aluno programando");
    }

    public void fazerAniversario(){
        System.out.println("Aluno fazendo aniversário! Parabéns! \nNova idade:"+ (idade+1));
    }
}