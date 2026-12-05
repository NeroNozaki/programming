import java.util.*;

public class Main {
    static public void main(String[] args) {
        Set<String> nomes = new HashSet<>();
        Map<String, String> dicionario = new HashMap<>();

        nomes.add("maria");
        nomes.add("joao");
        nomes.add("felipe");
        nomes.add("jose");
        nomes.add("arthur");
        nomes.add("nicolas");
        nomes.add("matheus");
        nomes.add("leonardo");
        nomes.add("aninha");
        nomes.add("clara");

        nomes.add("nicolas");

        nomes.contains("jose");

        nomes.remove("maria");


        dicionario.put("carro", "veiculo com 4 rodas.");
        dicionario.put("moto", "veiculo com 2 rodas.");

        Iterator<String> it = dicionario.keySet().iterator();
        Iterator<String> it2 = dicionario.values().iterator();

        for (int i = 0; i < dicionario.size(); i++) {
            System.out.print(it.next());
            System.out.print(": ");
            System.out.println(it2.next());
        }
    }
}
