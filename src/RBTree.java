import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

@SuppressWarnings("hiding")
public class RBTree <Product extends Comparable<Product>>{
	Node<Product> root;
	
	
	
	public void insertNode(Node<Product> productToInsert ) {
		// Baum leer? Wurzel schwarz
	    if (root == null) {
	        root = productToInsert;
	        root.color = Node.BLACK;  // Fall 1: erster Knoten der eingefügt wird ist schwarz
	        return;
	    }

	  //Knoten zum traversieren initiallsieren
	    Node<Product> traverse = root;
	    Node<Product> parent = null;

	    while (traverse != null) {
	        parent = traverse;  // Merke den aktuellen Knoten als Elternknoten
	        int compareResult = productToInsert.data.compareTo(traverse.data);

	        if (compareResult < 0) {
	            traverse = traverse.left;  // Links, wenn Preis kleiner
	        } else if (compareResult > 0) {
	            traverse = traverse.right;  // Rechts weiter, wenn der Preis größer ist
	        } else {
	            throw new IllegalArgumentException("Node existiert bereits");
	        }
	    }

	    // Füge den neuen Knoten als Kind des Elternknotens hinzu
	    if (productToInsert.data.compareTo(parent.data) < 0) {
	        parent.left = productToInsert;  // neuer Knoten = linkes Kind
	    } else {
	        parent.right = productToInsert;  // neuer Knoten = rechtes Kind
	    }

	    // parent
	    productToInsert.parent = parent;

	    // parentknoten immer rot
	    productToInsert.color = Node.RED;

	    // R/S Eigenschaften wiederherstellen
	    fixRedBlackPropertiesAfterInsert(productToInsert);
	}

	    

	
	private void fixRedBlackPropertiesAfterInsert(Node<Product> node) {
	    // Solange der Knoten nicht die Wurzel ist und der Elternknoten rot ist
	    while (node != root && node.parent != null && node.parent.color == Node.RED) {
	        // Überprüfe, ob der Elternknoten des aktuellen Knotens der linke Kindknoten des Großelternknotens ist
	        if (node.parent == node.parent.parent.left) {
	            Node<Product> uncle = node.parent.parent.right;
	            if (uncle != null && uncle.color == Node.RED) {
	            	// Fall 3 : Wenn Onkel existiert und rot ist, wird Onkel und parent auf schwarz gesetzt
	                node.parent.color = Node.BLACK;
	                uncle.color = Node.BLACK;
	                node.parent.parent.color = Node.RED;
	                node = node.parent.parent;  // Nach oben verschieben
	            } else {
	            	// Fall 5 : Der Onkel ist schwarz - Rotationen und Umfärbungen durchführen
	                if (node == node.parent.right) {
	                    node = node.parent;
	                    rotateLeft(node);  // neuer Knoten rechtes Kind ?, rotiere nach links
	                }
	                node.parent.color = Node.BLACK;
	                node.parent.parent.color = Node.RED;
	                rotateRight(node.parent.parent);  // Rotieren nach rechts beim Großelternknoten
	            }
	        } else {
	            Node<Product> uncle = node.parent.parent.left;
	            if (uncle != null && uncle.color == Node.RED) {
	                // Fall 3: Wenn Onkel existiert und rot ist, wird Onkel und parent auf schwarz gesetzt
	                node.parent.color = Node.BLACK;
	                uncle.color = Node.BLACK;
	                node.parent.parent.color = Node.RED;
	                node = node.parent.parent;  // Nach oben verschieben
	            } else {
	            	// Fall 4 : Der Onkel ist schwarz - Rotationen und Umfärbungen durchführen
	                if (node == node.parent.left) {
	                    node = node.parent;
	                    rotateRight(node);  // neuer Knoten linkeds Kind? , rotiere parent nach rechts
	                }
	                node.parent.color = Node.BLACK;
	                node.parent.parent.color = Node.RED;
	                rotateLeft(node.parent.parent);  // Rotieren nach links beim Großelternknoten
	            }
	        }
	    }

	    root.color = Node.BLACK;  //Fall 2 : Wurzel wird immer auf schwarz gesetzt
	}
	
	
	
	private void rotateLeft(Node<Product> node) {
	    Node<Product> rightChild = node.right;
	    node.right = rightChild.left;
	    if (rightChild.left != null) {
	        rightChild.left.parent = node;
	    }
	    rightChild.parent = node.parent;
	    if (node.parent == null) {
	        root = rightChild;
	    } else if (node == node.parent.left) {
	        node.parent.left = rightChild;
	    } else {
	        node.parent.right = rightChild;
	    }
	    rightChild.left = node;
	    node.parent = rightChild;
	}

	private void rotateRight(Node<Product> node) {
	    Node<Product> leftChild = node.left;
	    node.left = leftChild.right;
	    if (leftChild.right != null) {
	        leftChild.right.parent = node;
	    }
	    leftChild.parent = node.parent;
	    if (node.parent == null) {
	        root = leftChild;
	    } else if (node == node.parent.right) {
	        node.parent.right = leftChild;
	    } else {
	        node.parent.left = leftChild;
	    }
	    leftChild.right = node;
	    node.parent = leftChild;
	}
	
	
	
	
	// Methode zur Ausgabe des Baums im DOT-Format
    public void printDOT(String filename) {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph RBTree {\n");
        sb.append("  node [shape=record, style=filled, fillcolor=lightyellow];\n"); // Knotenfarben

        // Rekursive Methode, um den Baum zu traversieren
        printDOTRecursively(sb, root);

        sb.append("}\n");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Rekursive Methode zum Hinzufügen von Knoten und Kanten im DOT-Format
    private void printDOTRecursively(StringBuilder sb, Node<Product> node) {
        if (node == null) {
            return;
        }

        // Knoten hinzufügen
        sb.append("  " + node.hashCode() + " [label=\"" + node.data + " | " + (node.color == Node.RED ? "RED" : "BLACK") + "\"];\n");

        // Kanten hinzufügen
        if (node.left != null) {
            sb.append("  " + node.hashCode() + " -> " + node.left.hashCode() + ";\n");
            printDOTRecursively(sb, node.left);
        }
        if (node.right != null) {
            sb.append("  " + node.hashCode() + " -> " + node.right.hashCode() + ";\n");
            printDOTRecursively(sb, node.right);
        }
    }

	



	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
