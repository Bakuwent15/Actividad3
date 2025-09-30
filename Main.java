public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();

        deck.shuffle();   // Mezclamos
        deck.head();      // Mostramos la primera carta
        deck.pick();      // Tomamos una al azar
        deck.hand();      // Pedimos 5 cartas
    }
}
