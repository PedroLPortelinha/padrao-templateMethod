package padroescomportamentais.templatemethod;

import java.util.List;

/**
 * Relatório mensal de vendas.
 * Considera desempenho "Bom" quando o faturamento mensal supera R$ 30.000,00.
 */
public class RelatorioVendasMensal extends RelatorioVenda {

    public RelatorioVendasMensal(String periodo, List<Venda> vendas) {
        super(periodo, vendas);
    }

    @Override
    public String verificarDesempenho() {
        return calcularTotal() >= 30000.0 ? "Bom" : "Ruim";
    }

    @Override
    public String getTipo() {
        return "RelatorioMensal";
    }
}
