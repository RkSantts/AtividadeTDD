import java.util.ArrayList;
import java.util.List;

public class Carrinho {

    private List<Item> itens = new ArrayList<>();

    public void adicionar(Item item) {
        itens.add(item);
    }

    public void remover(Item item) {
        itens.remove(item);
    }

    public int getQuantidadeDeItens() {
        return itens.size();
    }

    public double calcularTotal() {
        double total = 0.0;

        for (Item item : itens) {
            total += item.valor;
        }
        return total;
    }
}
