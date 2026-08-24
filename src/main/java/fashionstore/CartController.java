package fashionstore;

import fashionstore.entity.Product;
import fashionstore.repository.ProductRepository;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final ProductRepository productRepository;

    public CartController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable Long id, HttpSession session) {

        List<Long> cart = (List<Long>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        cart.add(id);

        session.setAttribute("cart", cart);

        System.out.println("Product added to cart: " + id);

        return "redirect:/products/" + id;
    }

    @GetMapping
    public String viewCart(HttpSession session, Model model) {

        List<Long> cartIds = (List<Long>) session.getAttribute("cart");

        if (cartIds == null) {
            cartIds = new ArrayList<>();
        }

        // Count how many times each product appears
        java.util.Map<Long, Integer> quantities = new java.util.HashMap<>();

        for (Long id : cartIds) {
            quantities.put(id, quantities.getOrDefault(id, 0) + 1);
        }

        List<Product> cartProducts = new ArrayList<>();
        double cartTotal = 0;

        for (Long id : quantities.keySet()) {

            Product product = productRepository.findById(id).orElse(null);

            if (product != null) {
                cartProducts.add(product);

                int quantity = quantities.get(id);
                cartTotal += product.getPrice() * quantity;
            }
        }

        model.addAttribute("cartProducts", cartProducts);
        model.addAttribute("cartQuantities", quantities);
        model.addAttribute("cartTotal", cartTotal);

        return "cart";
    }

    @PostMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id, HttpSession session) {

        List<Long> cart = (List<Long>) session.getAttribute("cart");

        if (cart != null) {
            cart.remove(id);
            session.setAttribute("cart", cart);
        }

        return "redirect:/cart";
    }

    @PostMapping("/increase/{id}")
    public String increaseQuantity(@PathVariable Long id, HttpSession session) {

        List<Long> cart = (List<Long>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        cart.add(id);

        session.setAttribute("cart", cart);

        return "redirect:/cart";
    }

    @PostMapping("/decrease/{id}")
    public String decreaseQuantity(@PathVariable Long id, HttpSession session) {

        List<Long> cart = (List<Long>) session.getAttribute("cart");

        if (cart != null) {
            cart.remove(id);
            session.setAttribute("cart", cart);
        }

        return "redirect:/cart";
    }
    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {

        List<Long> cartIds = (List<Long>) session.getAttribute("cart");

        if (cartIds == null || cartIds.isEmpty()) {
            return "redirect:/cart";
        }

        double cartTotal = 0;

        for (Long id : cartIds) {
            Product product = productRepository.findById(id).orElse(null);

            if (product != null) {
                cartTotal += product.getPrice();
            }
        }

        model.addAttribute("cartTotal", cartTotal);

        return "checkout";
    }
}