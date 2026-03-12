import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TesteNivel3 {

    @Test
    void testCalculoDescontoDeDezPorcento() {
        Venda venda = new Venda();

        double valorFinal = venda.aplicarDesconto(100);
        assertEquals(90, valorFinal);
    }

    @Test
    void testCalculoDescontoVip() {
        Venda venda = new Venda();

        venda.setClienteVIP(true);

        double valorFinal = venda.aplicarDesconto(100);
        assertEquals(80, valorFinal);
    }

    @Test
    void testCalculoDeMedia() {
        Aluno aluno = new Aluno();
        double media = aluno.calcularMedia(8.0, 6.0);
        assertEquals(7.0, media);
    }


    @Test
    void testAlunoAprovado() {
        Aluno aluno = new Aluno();
        boolean aprovado = aluno.isAprovado(8.0, 6.0);
        assertTrue(aprovado);
    }


    @Test
    void testAlunoReprovado() {
        Aluno aluno = new Aluno();
        boolean aprovado = aluno.isAprovado(5.0, 5.0);
        assertFalse(aprovado);
    }
}
