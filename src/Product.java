
public class Product implements Comparable<Product> {

	String name;
	double price;

	public Product(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return name + " | " + String.format("%.2f", price); // Einfacheres Printformat zur Ausgabe
		// return "Product{name='" + name + "', price=" + price + "}";
	}

	@Override
	public int compareTo(Product other) {
		if (this.price < other.price) {
			return -1; // Das aktuelle Produkt ist "kleiner"
		} else if (this.price > other.price) {
			return 1; // Das aktuelle Produkt ist "größer"
		} else {
			return 0; // Die Produkte haben denselben Preis
		}
	}
}
