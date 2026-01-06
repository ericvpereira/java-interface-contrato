package model.entities;

public class Pix implements Pagamento{

    private double valor;

    @Override
    public void pagar(double valor) {
        this.valor = valor;
        System.out.println("Pagamento realizado via Pix.");
    }

    @Override
    public String toString() {
        return "Pix - Valor pago: R$ " + String.format("%.2f", valor);
    }
}
