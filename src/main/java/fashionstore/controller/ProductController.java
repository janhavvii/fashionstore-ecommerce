package fashionstore.controller;

import fashionstore.entity.Product;
import fashionstore.repository.ProductRepository;
import fashionstore.repository.ReviewRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final ReviewRepository reviewRepository;

    public ProductController(
            ProductRepository productRepository,
            ReviewRepository reviewRepository) {

        this.productRepository = productRepository;
        this.reviewRepository = reviewRepository;
    }

    @GetMapping
    public String showProducts(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            Model model) {

        List<Product> products;

        if (search != null && !search.trim().isEmpty()) {

            products = productRepository.findByNameContainingIgnoreCase(search);

        } else if (category != null && !category.trim().isEmpty()) {

            products = productRepository.findByCategoryNameIgnoreCase(category);

        } else {

            products = productRepository.findAll();
        }

        model.addAttribute("products", products);
        model.addAttribute("search", search);
        model.addAttribute("category", category);

        return "products";
    }

    @GetMapping("/api")
    @ResponseBody
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public String productDetails(
            @PathVariable Long id,
            Model model) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        model.addAttribute("product", product);

        model.addAttribute(
                "reviews",
                reviewRepository.findByProductOrderByReviewDateDesc(product)
        );

        return "product-details";
    }
}