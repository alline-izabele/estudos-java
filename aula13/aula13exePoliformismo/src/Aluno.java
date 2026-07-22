public class Aluno extends Pessoa{
    private int ra;

    public Aluno(String nome, int ra){
        super(nome);
        this.ra = ra;
    }
    public int getRa(){
        return ra;
    }
    public void setRa(int ra){
        this.ra = ra;
    }

    @Override
    public void mostrar(){
        System.out.println("É um aluno");
    }

    public void estudar(){
        System.out.println("Aluno estudando");
    }
}
