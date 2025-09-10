import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        List<Contato> contatos = new ArrayList<>();

        contatos.add(new Contato("Jessica", "1198510-8144"));
        contatos.add(new Contato("Marcus", "1198685-1498"));

        System.out.println("Lista de contatos:");
        for (Contato c : contatos) {
            c. exibirContato();
        }
    }
}