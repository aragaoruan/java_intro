package Fundamentos.Optional;

public class Main {
	static void main(String[] args) {
		ProductRepo repo = new ProductRepo();

		Product product = repo.findById(10).orElse(new Product(-1, "Produto inexistente", 0));
		System.out.println(product.toString());
	}
}
