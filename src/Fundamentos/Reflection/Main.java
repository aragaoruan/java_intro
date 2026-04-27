package Fundamentos.Reflection;

import Fundamentos.Optional.Product;

public class Main {
	public static void main(String[] args) throws Exception {
		Product product = new Product(1, "Laptop", 999.99);
		ClassExplorer.explorer(product);
	}
}
