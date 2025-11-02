package metier;

import dao.IDao;
import entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements IProductService {

    @Autowired
    private IDao<Product> productDao;

    @Override
    public boolean addProduct(Product product) {
        return productDao.create(product);
    }

    @Override
    public boolean updateProduct(Product product) {
        return productDao.update(product);
    }

    @Override
    public boolean deleteProduct(Product product) {
        return productDao.delete(product);
    }

    @Override
    public Product findProductById(int id) {
        return productDao.findById(id);
    }

    @Override
    public List<Product> findAllProducts() {
        return productDao.findAll();
    }
}
