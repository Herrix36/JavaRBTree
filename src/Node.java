@SuppressWarnings("hiding")
public class Node<Product> {
	public static final boolean RED = true;
	public static final boolean BLACK = false;

	Product data;
	Node<Product> left, right, parent;
	boolean color; // true for red, false for black

	Node(Product data) {
		this.data = data;
		this.color = RED;
		this.left = null;
		this.right = null;

	}
}
