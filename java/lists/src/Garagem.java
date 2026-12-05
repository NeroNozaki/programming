import java.util.*;

public class Garagem {
    private List<Carro> carros = new ArrayList<>();

    void adicionarCarro(String nome) {
        carros.add(new Carro(nome));
    }

    @Override
    public String toString() {
        String result = "garagem [\n";
        for (Carro carro : carros) {
            result += "    " + carro.toString() + "\n";
        }
        return result + "]";
    }
}
