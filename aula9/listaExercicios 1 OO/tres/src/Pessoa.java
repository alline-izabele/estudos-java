public class Pessoa {
    private int idade;
    private int diaNasc;
    private int mesNasc;
    private int anoNasc;
    private String nome;

    public Pessoa(){
        this.idade = 0;
        this.diaNasc = 0;
        this.mesNasc = 0;
        this.anoNasc = 0;
        this.nome = "";
    }
    public Pessoa(int diaNasc, int mesNasc, int anoNasc){
        if(diaNasc < 1 || diaNasc > 31){
            System.out.println("Dia inválido");
        }
        else{
            this.diaNasc = diaNasc;
        }

        if(mesNasc < 1 || mesNasc > 12){
            System.out.println("Mês inválido");
        }
        else{
            this.mesNasc = mesNasc;
        }

        if(anoNasc < 1000){
            System.out.println("Ano inválido");
        }
        else{
            this.anoNasc = anoNasc;
        }
    }
    public Pessoa(int diaNasc, int mesNasc, int anoNasc, String nome){
        if(diaNasc < 1 || diaNasc > 31){
            System.out.println("Dia inválido");
        }
        else{
            this.diaNasc = diaNasc;
        }

        if(mesNasc < 1 || mesNasc > 12){
            System.out.println("Mês inválido");
        }
        else{
            this.mesNasc = mesNasc;
        }

        if(anoNasc < 1000){
            System.out.println("Ano inválido");
        }
        else{
            this.anoNasc = anoNasc;
        }
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getDia() {
        return diaNasc;
    }

    public void setDia(int diaNasc) {
        if(diaNasc < 1 || diaNasc > 31){
            System.out.println("Dia inválido");
        }
        else{
            this.diaNasc = diaNasc;
        }
    }

    public int getMes() {
        return mesNasc;
    }

    public void setMes(int mesNasc) {
        if(mesNasc < 1 || mesNasc > 12){
            System.out.println("Mês inválido");
        }
        else{
            this.mesNasc = mesNasc;
        }
    }

    public int getAno() {
        return anoNasc;
    }

    public void setAno(int anoNasc) {
        if(anoNasc < 1000){
            System.out.println("Ano inválido");
        }
        else{
            this.anoNasc = anoNasc;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int calculaIdade(int diaAtual, int mesAtual, int anoAtual){
        int idadeAno;
        idadeAno = anoAtual - this.anoNasc;
        if(this.mesNasc < mesAtual && this.diaNasc < diaAtual){
            this.idade = idadeAno - 1;
        }
        else {
            this.idade = idadeAno;
        }
        return this.idade;
    }

    public void informaNome(){
        System.out.println("O nome é: "+this.nome+".");
    }
    public void informaIdade(){
        System.out.println("A idade de "+this.nome+" é: "+this.idade);
    }
}
