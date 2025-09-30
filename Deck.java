import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    private List<Card> Cartas;   // Para guardar las cartas
    private Random random;

    public Deck() {
        Cartas = new ArrayList<>();
        random = new Random();
        inicializarDeck();
    }

    private void inicializarDeck() {
        String[] Palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
        String[] Colores = {"Negro", "Rojo"};
        String[] Valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q", "K"};

        for (String Palo : Palos) {
            String Color = (Palo.equals("Tréboles") || Palo.equals("Picas")) ? Colores[0] : Colores[1];
            for (String Valor : Valores) {
                Cartas.add(new Card(Palo, Color, Valor));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(Cartas);
        System.out.println("Se mezcló el Deck.");
    }

    public void head() {
        if (!Cartas.isEmpty()) {
            Card Carta = Cartas.remove(0);
            System.out.println(Carta);
            System.out.println("Quedan " + Cartas.size() + " Cartas en deck");
        } else {
            System.out.println("No quedan Cartas en el deck.");
        }
    }

    public void pick() {
        if (!Cartas.isEmpty()) {
            int index = random.nextInt(Cartas.size());
            Card Carta = Cartas.remove(index);
            System.out.println(Carta);
            System.out.println("Quedan " + Cartas.size() + " Cartas en deck");
        } else {
            System.out.println("No quedan Cartas en el deck.");
        }
    }

    public void hand() {
        if (Cartas.size() >= 5) {
            for (int i = 0; i < 5; i++) {
                Card Carta = Cartas.remove(0);
                System.out.println(Carta);
            }
            System.out.println("Quedan " + Cartas.size() + " cartas en deck");
        } else {
            System.out.println("No hay suficientes Cartas para dar una mano.");
        }
    }
}
