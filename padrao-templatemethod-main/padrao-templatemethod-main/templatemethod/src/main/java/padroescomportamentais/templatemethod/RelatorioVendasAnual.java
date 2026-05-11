package padroescomportamentais.templatemethod;

import java.util.List;

/**
 * Relatório anual de vendas.
 * Considera desempenho "Bom" quando o faturamento anual supera R$ 500.000,00.
 */
public class RelatorioVendasAnual extends RelatorioVenda {

    public RelatorioVendasAnual(String periodo, List<Venda> vendas) {
        super(periodo, vendas);
    }

    @Override
    public String verificarDesempenho() {
        return calcularTotal() >= 500000.0 ? "Bom" : "Ruim";
    }

    @Override
    public String getTipo() {
        return "RelatorioAnual";
    }
}
