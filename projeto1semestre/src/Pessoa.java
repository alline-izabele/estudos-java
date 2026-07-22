public abstract class Pessoa{
    private String nome;
    private int idade;
    private char FouM;
    private String cpf;
    private int qtdItensComprados;


    public Pessoa(){};
    public Pessoa(String nome, int idade, char fouM, String cpf) {

        this.nome = nome;
        this.idade = idade;
        this.FouM = fouM;
        this.cpf = cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setFouM(char fouM) {
        FouM = fouM;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public char getFouM() {
        return FouM;
    }

    public String getCpf() {
        return cpf;
    }

    public void setQtdItensComprados(int qtdItensComprados) {
        this.qtdItensComprados = qtdItensComprados;
    }

    public int getQtdItensComprados() {
        return qtdItensComprados;
    }
}
