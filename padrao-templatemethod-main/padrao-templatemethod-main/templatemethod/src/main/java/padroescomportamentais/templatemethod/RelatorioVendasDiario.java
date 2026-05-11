package padroescomportamentais.templatemethod;

import java.util.List;

/**
 * Relatório diário de vendas.
 * Considera desempenho "Bom" quando o faturamento do dia supera R$ 1.000,00.
 */
public class RelatorioVendasDiario extends RelatorioVenda {

    public RelatorioVendasDiario(String periodo, List<Venda> vendas) {
        super(periodo, vendas);
    }

    @Override
    public String verificarDesempenho() {
        return calcularTotal() >= 1000.0 ? "Bom" : "Ruim";
    }
}
