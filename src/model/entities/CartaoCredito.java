package model.entities;

public class CartaoCredito implements Pagamento {

    private double valor;

    @Override
    public void pagar(double valor) {
        this.valor = valor;
        System.out.println("Pagamento realizado no cartão de crédito.");
    }

    @Override
    public String toString() {
        return "Cartão de Crédito - Valor pago: R$ " + String.format("%.2f", valor);
    }

}
