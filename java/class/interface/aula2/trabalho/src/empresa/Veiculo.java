public abstract class Veiculo {
    protected String placa;
    protected double distancia;

    double calcularTarifa() { return 0.0; }
    void exibirDados() {
        System.out.println("placa: " + placa);
        System.out.println("distancia: " + distancia);
    }

    Veiculo(String placa, double distancia) {
        this.placa = placa;
        this.distancia = distancia;
    }
}

class Carro extends Veiculo {
    double calcularTarifa() {
        return 5.0 + (2.0 * distancia);
    }

    Carro(String placa, double distancia) {
        super(placa, distancia);
    }
}

class Moto extends Veiculo {
    double calcularTarifa() {
        return 3.0 + (1.5 * distancia);
    }

    Moto(String placa, double distancia) {
        super(placa, distancia);
    }
}

class Caminhao extends Veiculo {
    double calcularTarifa() {
        return 10.0 + (3.0 * distancia);
    }

    Caminhao(String placa, double distancia) {
        super(placa, distancia);
    }
}

class CarroExecutivo extends Carro {
    double calcularTarifa() {
        return super.calcularTarifa() * 1.25;
    }

    CarroExecutivo(String placa, double distancia) {
        super(placa, distancia);
    }
}
