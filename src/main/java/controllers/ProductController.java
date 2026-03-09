package controllers;
package controllers;

import dao.IDao;
import entities.Category;
import entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IDao<Product> productDao;

    @Autowired
    private IDao<Category> categoryDao;

    // Afficher la liste des produits
    @GetMapping
    public String listProducts(Model model) {
        List<Product> products = productDao.findAll();
        model.addAttribute("products", products);
        return "products"; // nom de la vue JSP/Thymeleaf
    }

    // Formulaire pour créer un produit
    @GetMapping("/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryDao.findAll());
        return "product_form";
    }

    // Sauvegarde du produit
    @PostMapping
    public String saveProduct(@ModelAttribute Product product) {
        productDao.create(product);
        return "redirect:/products";
    }
}
