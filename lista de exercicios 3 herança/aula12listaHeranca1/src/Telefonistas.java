public class Telefonistas extends Funcionario{
    private String codEst;

    public Telefonistas(String nome, double salario, String codEst){
        super(nome, salario);
        this.codEst = codEst;
    }
    public String getCodEst(){
        return codEst;
    }
    public void setCodEst(String codEst){
        this.codEst = codEst;
    }

    @Override
    public void mostraDados(){
        super.mostraDados();
        System.out.println(this.codEst);
    }
}
