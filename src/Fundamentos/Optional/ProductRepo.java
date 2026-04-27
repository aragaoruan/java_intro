package Fundamentos.Optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepo {

	private List<Product> database;

	public ProductRepo() {
		this.database = new ArrayList<>() {{
			add(new Product(1, "Computador", 1000.0));
			add(new Product(2, "Mouse", 50.0));
			add(new Product(3, "teclado", 100.0));

		}};
	}

	public Optional<Product> findById(int id) {
		for (Product p : database) {
			if (p.getId() == id) {
				return Optional.of(p);
			}
		}
		return Optional.empty();
	}
}
