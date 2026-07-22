public class Animal {
    private String nome;
    private int idade;

    public Animal(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public int getIdade(){
        return idade;
    }

    public void setIdade(){
        this.idade = idade;
    }

    public void emitirSom(){
    }

    public void mostrar(){
        System.out.println("É um animal");
        System.out.println("Nome: " + this.getNome());
    }
}
