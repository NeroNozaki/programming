public abstract class Transacao {
    protected String descricao;
    protected double valor;

    double processar() { return 0.0; }

    Transacao(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }
}

class Pix extends Transacao {
    double processar() {
        return valor * 1.005;
    }

    Pix(String descricao, double valor) {
        super(descricao, valor);
    }
}

class CartaoCredito extends Transacao {
    double processar() {
        return valor * 1.03;
    }

    CartaoCredito(String descricao, double valor) {
        super(descricao, valor);
    }
}

class CartaoDebito extends Transacao {
    double processar() {
        return valor * 1.01;
    }

    CartaoDebito(String descricao, double valor) {
        super(descricao, valor);
    }
}
