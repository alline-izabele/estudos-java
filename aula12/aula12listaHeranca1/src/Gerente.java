public class Gerente extends Funcionario{
    private String user;
    private String pwrd;

    public Gerente(){
        super(getNome(), salario);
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

}
