import java.util.List;

public class FiltrarMulheres {
    public static void main(String[] args) {

        List<String> lista = LeitorDeNomes.lerLista();

        System.out.println("\nMulheres encontradas:");

        lista.stream()
                .filter(item -> item.split("-")[1].equalsIgnoreCase("F"))
                .forEach(item -> System.out.println(item.split("-")[0]));
    }
}
