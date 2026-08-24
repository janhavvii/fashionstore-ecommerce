package fashionstore;

import fashionstore.entity.Product;
import fashionstore.entity.Review;
import fashionstore.entity.User;
import fashionstore.repository.ProductRepository;
import fashionstore.repository.ReviewRepository;
import fashionstore.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class ReviewController {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ReviewController(
            ReviewRepository reviewRepository,
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/reviews/add/{productId}")
    public String addReview(
            @PathVariable Long productId,
            @RequestParam int rating,
            @RequestParam String comment,
            Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Review review = new Review();

        review.setRating(rating);
        review.setComment(comment);
        review.setReviewDate(LocalDateTime.now());
        review.setUser(user);
        review.setProduct(product);

        reviewRepository.save(review);

        return "redirect:/products/" + productId;
    }
}