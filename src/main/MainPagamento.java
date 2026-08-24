package main;

import model.*;

public class MainPagamento {
    public static void main(String[] args) {
        ProcessadorPagamento finalPag = new ProcessadorPagamento();
        Pagamento p = new PagamentoPix();
        Pagamento c = new PagamentoCartao();

        finalPag.finalizarCompra(100, p);
        finalPag.finalizarCompra(100, c);
    }
}
