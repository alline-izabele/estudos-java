public class CartaoCredito implements TipoPagamento{

    private double valor;
    private static final int diasFaturamento = 20;
    private int diasCorridos;
    private double porcentagemFinanceiraPaga = 0.1;

    public CartaoCredito(double valor, int diasCorridos){
        this.valor = valor;
        this.diasCorridos = diasCorridos;
    }

    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }

    /*public void setDiasFaturamento(int diasFaturamento){
        this.diasFaturamento = diasFaturamento;
    }*/
    @Override
    public int getDiasFaturamento() {
        return diasFaturamento;
    }

    /*public void setPorcentagemFinanceiraPaga(double porcentagemFinanceiraPaga){
        this.porcentagemFinanceiraPaga = porcentagemFinanceiraPaga;
    }*/
    @Override
    public double getPorcentagemFinanceiraPaga() {
        return porcentagemFinanceiraPaga;
    }

    public int getDiasCorridos() {
        return diasCorridos;
    }

    public void setDiasCorridos(int diasCorridos) {
        this.diasCorridos = diasCorridos;
    }

    @Override
    public double valorTotal(){
        double totalPFinanceira = valor*porcentagemFinanceiraPaga;

        return totalPFinanceira;
    }

    @Override
    public void verificarValidade(){
        if(diasCorridos > diasFaturamento){
            System.out.println("Pagamento expirou o prazo de validade");
        }
        else{
            System.out.println("Valor total:");
            System.out.println(valorTotal());
        }
    }
}
