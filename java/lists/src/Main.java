import java.util.*;

public class Main {
    public static void main(String[] args) {
        Garagem garagem = new Garagem();

        garagem.adicionarCarro("Sedan");
        garagem.adicionarCarro("Ferrari");
        garagem.adicionarCarro("Camaro");
        garagem.adicionarCarro("Fusca");
        System.out.println(garagem);
    }
}

