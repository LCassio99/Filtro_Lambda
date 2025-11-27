import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LeitorDeNomes {

    public static List<String> lerLista() {
        Scanner sc = new Scanner(System.in);
        List<String> lista = new ArrayList<>();

        System.out.println("Digite nomes no formato Nome-Sexo (ex: Ana-F).");
        System.out.println("Você pode digitar vários separados por vírgulas.");
        System.out.println("Digite 'sair' para terminar.\n");

        String entrada;

        while (true) {
            entrada = sc.nextLine();

            if (entrada.equalsIgnoreCase("sair"))
                break;

            // Divide por vírgula a linha inteira
            String[] partes = entrada.split(",");

            // Remove espaços extras e adiciona cada item
            for (String item : partes) {
                item = item.trim();
                if (!item.isEmpty()) {
                    lista.add(item);
                }
            }
        }

        return lista;
    }
}
