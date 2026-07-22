public class Gerente extends Funcionario{
    private String user;
    private String pwrd;

    public Gerente(String nome, double salario, String user, String pwrd){
        super(nome, salario);
        this.user = user;
        this.pwrd = pwrd;
    }

    public String getUser(){
        return user;
    }
    public void setUser(String user){
        this.user = user;
    }

    public String getPwrd(){
        return pwrd;
    }
    public void setPwrd(String pwrd){
        this.pwrd = pwrd;
    }

    @Override
    public double calcBonificacao() {
        return getSalario()*0.2;
    }

    @Override
    public void mostraDados(){
        super.mostraDados();
        System.out.println(this.user);
        System.out.println(this.pwrd);
    }
}
