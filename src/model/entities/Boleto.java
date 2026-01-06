package model.entities;

public class Boleto implements Pagamento{

    private double valor;

    @Override
    public void pagar(double valor) {
        this.valor = valor;
        System.out.println("Boleto gerado");
    }

    @Override
    public String toString() {
        return "Boleto - Valor pago: R$ " + String.format("%.2f", valor);
    }
}
