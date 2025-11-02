import dao.IDao;
import entities.Category;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class PresentationCategory {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        @SuppressWarnings("unchecked")
        IDao<Product> productDao = (IDao<Product>) context.getBean("productDao");

        Category cat = new Category("Électronique");

        Product p1 = new Product();
        p1.setName("Smartphone");
        p1.setPrice(1200.0);
        p1.setCategory(cat);

        Product p2 = new Product();
        p2.setName("Ordinateur");
        p2.setPrice(2500.0);
        p2.setCategory(cat);

        productDao.create(p1);
        productDao.create(p2);

        System.out.println("✅ Catégorie et produits enregistrés avec succès !");
    }
}
