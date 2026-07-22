public class Aluno extends Pessoa {
    private int ra;

    @Override
    public void mostrar(){
        /*System.out.println("Nome: "+ getNome());
        System.out.println("Idade: "+ getIdade());*/
        super.mostrar();
        System.out.println("RA: "+ ra);
    }

    public Aluno(String nome, int idade, int ra){
        super(nome, idade);
        this.ra = ra;
    }

    public int getRa() {
        return ra;
    }

    public void setRa(int ra) {
        this.ra = ra;
    }
}
