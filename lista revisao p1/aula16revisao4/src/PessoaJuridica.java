public class PessoaJuridica extends Clientes{
    private int cnpj;

    public PessoaJuridica(String nome, String end, int tel, int cnpj) {
        super(nome, end, tel);
        this.cnpj = cnpj;
    }

    public int getCnpj() {
        return cnpj;
    }

    public void setCnpj(int cnpj) {
        this.cnpj = cnpj;
    }
}
