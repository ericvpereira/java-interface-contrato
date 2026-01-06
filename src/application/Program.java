package application;

import model.entities.Boleto;
import model.entities.CartaoCredito;
import model.entities.Pagamento;
import model.entities.Pix;

import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {

        List<Pagamento> pagamentos = new ArrayList<>();

        Pagamento cartaoCredito = new CartaoCredito();
        cartaoCredito.pagar(850.00);
        pagamentos.add(cartaoCredito);

        Pagamento pix = new Pix();
        pix.pagar(150.00);
        pagamentos.add(pix);

        Pagamento boleto = new Boleto();
        boleto.pagar(300.00);
        pagamentos.add(boleto);

        System.out.println("\n--- RESUMO DOS PAGAMENTOS ---");
        for (Pagamento pagamento : pagamentos) {
            System.out.println(pagamento);
        }

    }
}
