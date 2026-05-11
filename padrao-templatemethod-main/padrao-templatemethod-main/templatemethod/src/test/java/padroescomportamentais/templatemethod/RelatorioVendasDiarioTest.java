package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para o RelatorioVendasDiario.
 * Critério de aprovação: faturamento do dia >= R$ 1.000,00 → "Bom", senão "Ruim".
 */
class RelatorioVendasDiarioTest {

    @Test
    void deveRetornarDesempenhoBom() {
        List<Venda> vendas = Arrays.asList(
                new Venda("Notebook", 1, 3200.00),
                new Venda("Mouse", 4, 89.90)
        );
        RelatorioVendasDiario relatorio = new RelatorioVendasDiario("07/05/2025", vendas);
        assertEquals("Bom", relatorio.verificarDesempenho());
    }

    @Test
    void deveRetornarDesempenhoRuim() {
        List<Venda> vendas = Collections.singletonList(
                new Venda("Cabo USB", 2, 15.00)
        );
        RelatorioVendasDiario relatorio = new RelatorioVendasDiario("07/05/2025", vendas);
        assertEquals("Ruim", relatorio.verificarDesempenho());
    }

    @Test
    void deveRetornarInfoPadraoDiario() {
        List<Venda> vendas = Arrays.asList(
                new Venda("Notebook", 1, 3200.00),
                new Venda("Mouse", 4, 89.90)
        );
        RelatorioVendasDiario relatorio = new RelatorioVendasDiario("07/05/2025", vendas);
        assertEquals("Relatorio{periodo='07/05/2025', totalVendas=2, resultado=Bom}",
                relatorio.getInfo());
    }

    @Test
    void deveCalcularTotalCorretamente() {
        List<Venda> vendas = Arrays.asList(
                new Venda("Monitor", 2, 899.00),
                new Venda("Teclado", 3, 245.00)
        );
        RelatorioVendasDiario relatorio = new RelatorioVendasDiario("07/05/2025", vendas);
        assertEquals(2533.00, relatorio.calcularTotal(), 0.001);
    }
}
