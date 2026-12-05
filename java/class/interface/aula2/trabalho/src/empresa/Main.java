public class Main {
    public static void main(String[] args) {
        Frota frota = new Frota();

        frota.adicionar(new Carro("placa", 50));
        frota.adicionar(new Moto("placa", 60));
        frota.adicionar(new Caminhao("placa", 100));
        frota.adicionar(new CarroExecutivo("placa", 150));
        frota.adicionar(new Carro("placa", 69));
        frota.listar();
    }
}

// Nicolas Novais Barreira - 2612657
// Mateus Ribeiro - 2610440
// Mauricio Cavalcante Linhares - 2526041
