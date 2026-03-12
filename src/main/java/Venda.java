public class Venda {

    private boolean isVip = false;

    public void setClienteVIP(boolean status) {
        this.isVip = status;
    }

    public double aplicarDesconto(double valorOriginal) {
        // Se a memória disser que é VIP, dá 20% de desconto (multiplica por 0.80)
        if (this.isVip == true) {
            return valorOriginal * 0.80;
        }

        // Se não for VIP, continua dando os 10% normais (multiplica por 0.90)
        return valorOriginal * 0.90;


    }
}
