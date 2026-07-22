public interface TipoPagamento {
    public int getDiasFaturamento();
    public double getPorcentagemFinanceiraPaga();
    public double valorTotal();
    public void verificarValidade();
}
