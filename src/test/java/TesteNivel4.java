import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TesteNivel4 {

    @Test
    void testAdicionarItem() {
        Carrinho carrinho = new Carrinho();
        Item celular = new Item("Celular", 1000.0);

        carrinho.adicionar(celular);


        assertEquals(1, carrinho.getQuantidadeDeItens());
    }


    @Test
    void testRemoverItem() {
        Carrinho carrinho = new Carrinho();
        Item capinha = new Item("Capinha", 50.0);

        carrinho.adicionar(capinha);
        carrinho.remover(capinha);

        assertEquals(0, carrinho.getQuantidadeDeItens());
    }


    @Test
    void testCalcularValorTotal() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionar(new Item("Mouse", 50.0));
        carrinho.adicionar(new Item("Teclado", 150.0));

        double total = carrinho.calcularTotal();


        assertEquals(200.0, total);
    }
}

