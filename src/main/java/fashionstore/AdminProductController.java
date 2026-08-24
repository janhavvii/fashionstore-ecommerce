package fashionstore;

import fashionstore.entity.Product;
import fashionstore.repository.CategoryRepository;
import fashionstore.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public AdminProductController(
            ProductRepository productRepository,
            CategoryRepository categoryRepository) {

        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public String manageProducts(Model model) {

        model.addAttribute("products", productRepository.findAll());

        return "admin-products";
    }

    @GetMapping("/add")
    public String addProductForm(Model model) {

        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepository.findAll());

        return "admin-product-form";
    }
    @GetMapping("/edit/{id}")
    public String editProduct(
            @PathVariable Long id,
            Model model) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        model.addAttribute("product", product);
        model.addAttribute("categories", categoryRepository.findAll());

        return "admin-product-form";
    }

    @PostMapping("/save")
    public String saveProduct(
            @ModelAttribute Product product,
            @RequestParam Long categoryId) {

        product.setCategory(
                categoryRepository.findById(categoryId)
                        .orElseThrow(() ->
                                new RuntimeException("Category not found"))
        );

        productRepository.save(product);

        return "redirect:/admin/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productRepository.deleteById(id);

        return "redirect:/admin/products";
    }
}