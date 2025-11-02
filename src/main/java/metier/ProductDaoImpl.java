package metier;

import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository("productDao")
public class ProductDaoImpl implements IDao<Product> {

    @Autowired
    private SessionFactory sessionFactory;

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    @Transactional
    public boolean create(Product product) {
        currentSession().save(product);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Product product) {
        currentSession().delete(product);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Product product) {
        currentSession().update(product);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Product findById(int id) {
        return currentSession().get(Product.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return currentSession().createQuery("from Product", Product.class).list();
    }
}
