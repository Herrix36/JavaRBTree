import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // Erstelle den RBTree für Product-Objekte
        RBTree<Product> rbTree = new RBTree<>();

        // Setze die Zufallsgeneratoren
       Random random = new Random();
        Set<Product> generatedProducts = new HashSet<>(); // Verwende Set, um doppelte Produkte zu vermeiden (Preis + Name)

        // Beispielhafte Produktnamen
        String[] productNames = {"ProductA", "ProductB", "ProductC", "ProductD", "ProductE", "ProductF", "ProductG", "ProductH", "ProductI", "ProductJ"};

        // Generiere 15 verschiedene Products und füge sie dem RBTree hinzu
        while (generatedProducts.size() < 15) {
            // Zufälligen Preis generieren zwischen 10.0 und 100.0
            double price = 10.0 + (100.0 - 10.0) * random.nextDouble();

            // Zufälligen Namen auswählen
            String name = productNames[random.nextInt(productNames.length)];

            // Neues Produkt erstellen
            Product product = new Product(name, price);

            // Produkt nur hinzufügen, wenn es noch nicht generiert wurde
            if (!generatedProducts.contains(product)) {
                generatedProducts.add(product);

                // Knoten für das Produkt erstellen
                Node<Product> newNode = new Node<>(product);

                // Produkt in den RBTree einfügen
                rbTree.insertNode(newNode);

                // Speichere den Baum nach jedem Einfügen als DOT-Datei
                rbTree.printDOT("rb_tree_step_" + generatedProducts.size() + ".dot");
            }
        }

        // Gib die generierten Produkte aus
        System.out.println("Generierte und eingefügte Produkte:");
        for (Product product : generatedProducts) {
            System.out.println(product);
        }
    }
}