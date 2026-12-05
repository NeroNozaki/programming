public class Frota {
    Veiculo[] veiculos = new Veiculo[5];
    int numero = 0;

    void adicionar(Veiculo veiculo) {
        if (numero < veiculos.length) {
            veiculos[numero] = veiculo;
            numero++;
        }
    }

    void listar() {
        for (int i = 0; i < numero; i++) {
            System.out.println();
            veiculos[i].exibirDados();
            System.out.println(veiculos[i].calcularTarifa());
        }
    }
}
