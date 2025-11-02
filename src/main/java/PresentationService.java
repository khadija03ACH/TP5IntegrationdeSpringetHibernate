import entities.Product;
import metier.IProductService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

import java.util.List;

public class PresentationService {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        IProductService productService = context.getBean(IProductService.class);

        // 1. Créer un produit
        Product p = new Product();
        p.setName("Produit Service 1");
        p.setPrice(350.0);
        productService.addProduct(p);

        System.out.println(" Produit ajouté avec succès : " + p.getName());

        // 2. Lire tous les produits
        List<Product> products = productService.findAllProducts();
        System.out.println("\nListe des produits :");
        for (Product pr : products) {
            System.out.println(" - " + pr.getId() + " : " + pr.getName() + " (" + pr.getPrice() + ")");
        }
    }
}
