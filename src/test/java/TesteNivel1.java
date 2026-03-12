import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TesteNivel1 {

    @Test
    public void somaDeDoisPositivos() {
    Calculadora calc = new Calculadora();
    int resultado = calc.somar(2,3);

    assertEquals(5,resultado);
    }

    @Test
    public void somaComNumeroNegativo() {
        Calculadora calc = new Calculadora();
        int resultado = calc.somar(5,-2);

        assertEquals(3,resultado);
    }

    @Test
    public void subtracaoSimples() {
        Calculadora calc = new Calculadora();
        int resultado = calc.subtrair(7,3);

        assertEquals(4,resultado);
    }

    @Test
    public void multiplicacaoSimples() {
        Calculadora calc = new Calculadora();
        int resultado = calc.multiplicar(4,3);

        assertEquals(12,resultado);
    }

    @Test
    public void divisaoSimples() {
        Calculadora calc = new Calculadora();
        int resultado = calc.dividir(10,2);

        assertEquals(5,resultado);
    }


    @Test
    public void divisaoPorZero()   {
        Calculadora calc = new Calculadora();
        assertThrows(IllegalArgumentException.class, () -> {
            calc.dividir(10, 0);
        });
    }
}
