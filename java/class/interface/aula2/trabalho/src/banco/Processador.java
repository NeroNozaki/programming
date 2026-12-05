public class Processador {
    static void executar(Transacao transacao) {
        System.out.println(transacao.processar());
    }

    static void executar(Transacao[] transacoes) {
        for (Transacao transacao : transacoes) {
            System.out.println(transacao.processar());
        }
    }
}
