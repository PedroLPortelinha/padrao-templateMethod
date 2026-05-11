package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para o RelatorioVendasMensal.
 * Critério de aprovação: faturamento mensal >= R$ 30.000,00 → "Bom", senão "Ruim".
 */
class RelatorioVendasMensalTest {

    @Test
    void deveRetornarDesempenhoBom() {
        List<Venda> vendas = Arrays.asList(
                new Venda("Notebook", 10, 3200.00),
                new Venda("Mouse", 50, 89.90)
        );
        RelatorioVendasMensal relatorio = new RelatorioVendasMensal("05/2025", vendas);
        assertEquals("Bom", relatorio.verificarDesempenho());
    }

    @Test
    void deveRetornarDesempenhoRuim() {
        List<Venda> vendas = Collections.singletonList(
                new Venda("Cabo USB", 10, 15.00)
        );
        RelatorioVendasMensal relatorio = new RelatorioVendasMensal("05/2025", vendas);
        assertEquals("Ruim", relatorio.verificarDesempenho());
    }

    @Test
    void deveRetornarInfoComTipoMensal() {
        List<Venda> vendas = Arrays.asList(
                new Venda("Notebook", 10, 3200.00),
                new Venda("Mouse", 50, 89.90)
        );
        RelatorioVendasMensal relatorio = new RelatorioVendasMensal("05/2025", vendas);
        assertEquals("RelatorioMensal{periodo='05/2025', totalVendas=2, resultado=Bom}",
                relatorio.getInfo());
    }

    @Test
    void deveRetornarInfoComTipoAnual() {
        List<Venda> vendas = Collections.singletonList(
                new Venda("Estoque completo", 1, 600000.00)
        );
        RelatorioVendasAnual relatorio = new RelatorioVendasAnual("2025", vendas);
        assertEquals("RelatorioAnual{periodo='2025', totalVendas=1, resultado=Bom}",
                relatorio.getInfo());
    }
}
