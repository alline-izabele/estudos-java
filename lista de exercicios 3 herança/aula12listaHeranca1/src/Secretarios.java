public class Secretarios extends Funcionario{
    private int ramal;

    public Secretarios(String nome, double salario, int ramal){
        super(nome, salario);
        this.ramal = ramal;
    }
    public int getRamal(){
        return ramal;
    }
    public void setRamal(int ramal){
        this.ramal = ramal;
    }
    @Override
    public void mostraDados(){
        super.mostraDados();
        System.out.println(this.ramal);
    }
}
