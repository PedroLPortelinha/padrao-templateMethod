package padroescomportamentais.templatemethod;

import java.util.List;

/**
 * Classe abstrata que define o Template Method do padrão.
 * O método getInfo() define a estrutura fixa do relatório.
 * As subclasses implementam verificarDesempenho() com critérios próprios
 * e podem sobrescrever getTipo() para personalizar a identificação.
 */
public abstract class RelatorioVenda {

    private String periodo;
    private List<Venda> vendas;

    public RelatorioVenda(String periodo, List<Venda> vendas) {
        this.periodo = periodo;
        this.vendas = vendas;
    }

    public String getPeriodo()    { return periodo; }
    public List<Venda> getVendas(){ return vendas; }

    /** Soma o valor total de todas as vendas do relatório. */
    public double calcularTotal() {
        return vendas.stream().mapToDouble(Venda::getTotal).sum();
    }

    /**
     * Passo variável: cada subclasse define seus critérios de "Bom" ou "Ruim".
     */
    public abstract String verificarDesempenho();

    /**
     * Hook: identifica o tipo do relatório. Pode ser sobrescrito pelas subclasses.
     */
    public String getTipo() {
        return "Relatorio";
    }

    /**
     * Template Method: monta as informações do relatório de forma padronizada.
     * Chama getTipo() e verificarDesempenho(), que variam por subclasse.
     */
    public String getInfo() {
        return getTipo() + "{" +
                "periodo='" + periodo + "'" +
                ", totalVendas=" + vendas.size() +
                ", resultado=" + verificarDesempenho() +
                '}';
    }
}
