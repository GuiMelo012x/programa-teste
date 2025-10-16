import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraDePrecosTest {

    private final CalculadoraDePrecos calculadora = new CalculadoraDePrecos();

    /**
     * Teste que DEVE PASSAR (valida a nova regra de negócio).
     */
    @Test
    void testeClienteFidelidade_ComCompraPequena_DevePassar() {
        List<Double> precos = List.of(50.0);
        double precoFinalEsperado = 45.0;
        double precoFinalReal = calculadora.calcularPrecoFinal(precos, true);
        assertEquals(precoFinalEsperado, precoFinalReal, "Cliente de fidelidade deve receber 10% de desconto.");
    }

    /**
     * Teste de regressão que DEVE FALHAR (detecta o bug).
     */
    @Test
    void testeClienteComum_ComCompraGrande_DeveFalharDevidoARegressao() {
        List<Double> precos = List.of(200.0);
        double precoFinalEsperado = 180.0;
        double precoFinalReal = calculadora.calcularPrecoFinal(precos, false);
        assertEquals(precoFinalEsperado, precoFinalReal, "O desconto de 10% para compras > R$100 não foi aplicado.");
    }
}