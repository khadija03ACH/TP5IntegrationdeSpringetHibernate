package metier;

import entities.Product;
import java.util.List;

public interface IProductService {
    boolean addProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(Product product);
    Product findProductById(int id);
    List<Product> findAllProducts();
}
