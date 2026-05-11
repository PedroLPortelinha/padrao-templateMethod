package padroescomportamentais.templatemethod;

/**
 * Modelo de dados que representa uma venda individual.
 * Utilizado como fonte de dados pelos relatórios do Template Method.
 */
public class Venda {

    private String produto;
    private int quantidade;
    private double valorUnitario;

    public Venda(String produto, int quantidade, double valorUnitario) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
    }

    public String getProduto()      { return produto; }
    public int getQuantidade()      { return quantidade; }
    public double getValorUnitario(){ return valorUnitario; }
    public double getTotal()        { return quantidade * valorUnitario; }
}
