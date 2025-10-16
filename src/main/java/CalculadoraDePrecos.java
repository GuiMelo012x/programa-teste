import java.util.List;

public class CalculadoraDePrecos {

    public double calcularPrecoFinal(List<Double> precos, boolean temDesconto) {
        // 1 - Calcula o subtotal
        double subtotal = 0.0;
        for (Double preco : precos) {
            subtotal += preco;
        }

        // BUG criado para teste é o bloco de código do desconto por valor foi removido "acidentalmente" abaixo.
        /* 
        
        if (subtotal > 100.0) {
            subtotal *= 0.90; // Aplica 10% de desconto por valor
        }
        
        */
        
        // 3. Aplica desconto de fidelidade (ATUALIZADO)
        
        if (temDesconto) {
            subtotal *= 0.90; // Desconto de 10%
        }

        return subtotal;
    }
}