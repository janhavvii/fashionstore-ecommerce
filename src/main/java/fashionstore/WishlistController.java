package fashionstore;

import fashionstore.entity.Product;
import fashionstore.entity.User;
import fashionstore.entity.Wishlist;
import fashionstore.repository.ProductRepository;
import fashionstore.repository.UserRepository;
import fashionstore.repository.WishlistRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class WishlistController {

    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public WishlistController(
            WishlistRepository wishlistRepository,
            UserRepository userRepository,
            ProductRepository productRepository) {

        this.wishlistRepository = wishlistRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @GetMapping("/wishlist")
    public String wishlist(
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Wishlist> wishlistItems = wishlistRepository.findByUser(user);

        model.addAttribute("wishlistItems", wishlistItems);

        return "wishlist";
    }

    @PostMapping("/wishlist/add/{productId}")
    public String addToWishlist(
            @PathVariable Long productId,
            Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (wishlistRepository
                .findByUserAndProductId(user, productId)
                .isEmpty()) {

            Wishlist wishlist = new Wishlist();
            wishlist.setUser(user);
            wishlist.setProduct(product);

            wishlistRepository.save(wishlist);
        }

        return "redirect:/products";
    }

    @PostMapping("/wishlist/remove/{id}")
    public String removeFromWishlist(
            @PathVariable Long id,
            Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Wishlist wishlist = wishlistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wishlist item not found"));

        if (wishlist.getUser().getId().equals(user.getId())) {
            wishlistRepository.delete(wishlist);
        }

        return "redirect:/wishlist";
    }
}