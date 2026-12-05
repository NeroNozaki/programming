public class Main {
    public static void main(String[] args) {
        Transacao[] transacoes = new Transacao[]{
            new Pix("desc", 10.99),
            new CartaoCredito("desc", 289.99),
            new CartaoDebito("desc", 14.99),
        };

        Processador.executar(transacoes);
    }
}

// Nicolas Novais Barreira - 2612657
// Mateus Ribeiro - 2610440
// Mauricio Cavalcante Linhares - 2526041
